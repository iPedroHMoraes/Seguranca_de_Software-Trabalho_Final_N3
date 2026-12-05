package com.seguranca.assinador.config;

import jakarta.annotation.PostConstruct;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.context.annotation.Configuration;

import java.security.Security;

/**
 * Registra o provedor Bouncy Castle na JVM, para que os servicos de
 * certificado, assinatura e validacao possam usa-lo pelo nome "BC".
 */
@Configuration
public class CriptografiaConfig {

    @PostConstruct
    void registrarBouncyCastle() {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }
}
