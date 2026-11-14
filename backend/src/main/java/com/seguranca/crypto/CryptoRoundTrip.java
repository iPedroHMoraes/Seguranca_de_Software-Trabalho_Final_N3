package com.seguranca.crypto;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.MGF1ParameterSpec;
import java.util.Arrays;
import java.util.Base64;

public class CryptoRoundTrip {

    private static final OAEPParameterSpec OAEP_PARAMETERS =
        new OAEPParameterSpec(
            "SHA-256",
            "MGF1",
            MGF1ParameterSpec.SHA256,
            PSource.PSpecified.DEFAULT
        );

    public static void main(String[] args) throws Exception {

        String mensagemOriginal =
            "Teste de criptografia hibrida - Trabalho Final N3.";

        byte[] dadosOriginais =
            mensagemOriginal.getBytes(StandardCharsets.UTF_8);

        // 1. Gerar par de chaves RSA de 2048 bits
        KeyPairGenerator geradorRSA =
            KeyPairGenerator.getInstance("RSA");

        geradorRSA.initialize(2048);

        KeyPair parRSA = geradorRSA.generateKeyPair();

        // 2. Gerar chave simetrica AES de 256 bits
        KeyGenerator geradorAES =
            KeyGenerator.getInstance("AES");

        geradorAES.init(256);

        SecretKey chaveAES = geradorAES.generateKey();

        // 3. Criptografar a mensagem com AES-GCM
        byte[] iv = new byte[12];
        SecureRandom.getInstanceStrong().nextBytes(iv);

        Cipher cifraAES =
            Cipher.getInstance("AES/GCM/NoPadding");

        cifraAES.init(
            Cipher.ENCRYPT_MODE,
            chaveAES,
            new GCMParameterSpec(128, iv)
        );

        byte[] mensagemCriptografada =
            cifraAES.doFinal(dadosOriginais);

        // 4. Criptografar a chave AES utilizando RSA
        Cipher cifraRSA =
            Cipher.getInstance(
                "RSA/ECB/OAEPWithSHA-256AndMGF1Padding"
            );

        cifraRSA.init(
            Cipher.ENCRYPT_MODE,
            parRSA.getPublic(),
            OAEP_PARAMETERS
        );

        byte[] chaveAESEncriptada =
            cifraRSA.doFinal(chaveAES.getEncoded());

        // 5. Recuperar a chave AES com a chave privada RSA
        cifraRSA.init(
            Cipher.DECRYPT_MODE,
            parRSA.getPrivate(),
            OAEP_PARAMETERS
        );

        byte[] chaveAESRestaurada =
            cifraRSA.doFinal(chaveAESEncriptada);

        SecretKey chaveAESRecuperada =
            new javax.crypto.spec.SecretKeySpec(
                chaveAESRestaurada,
                "AES"
            );

        // 6. Descriptografar a mensagem com AES
        cifraAES.init(
            Cipher.DECRYPT_MODE,
            chaveAESRecuperada,
            new GCMParameterSpec(128, iv)
        );

        byte[] mensagemRestaurada =
            cifraAES.doFinal(mensagemCriptografada);

        // 7. Comparar os hashes SHA-256
        MessageDigest sha256 =
            MessageDigest.getInstance("SHA-256");

        byte[] hashOriginal = sha256.digest(dadosOriginais);
        byte[] hashRestaurado = sha256.digest(mensagemRestaurada);

        String mensagemFinal =
            new String(mensagemRestaurada, StandardCharsets.UTF_8);

        System.out.println("=== TESTE DE CRIPTOGRAFIA HIBRIDA ===");
        System.out.println("RSA: 2048 bits");
        System.out.println("AES: 256 bits - GCM");
        System.out.println("RSA-OAEP: SHA-256");
        System.out.println();
        System.out.println("Mensagem original: " + mensagemOriginal);
        System.out.println("Mensagem restaurada: " + mensagemFinal);
        System.out.println();
        System.out.println(
            "Hash original: " +
            Base64.getEncoder().encodeToString(hashOriginal)
        );
        System.out.println(
            "Hash restaurado: " +
            Base64.getEncoder().encodeToString(hashRestaurado)
        );

        boolean mensagensIguais =
            Arrays.equals(dadosOriginais, mensagemRestaurada);

        boolean hashesIguais =
            Arrays.equals(hashOriginal, hashRestaurado);

        System.out.println();
        System.out.println(
            "Integridade confirmada: " +
            (mensagensIguais && hashesIguais)
        );
    }
}
