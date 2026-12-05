package com.seguranca.assinador.web;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Security;
import java.util.Map;

/**
 * Endpoint simples para confirmar que a API subiu e que o Bouncy Castle
 * esta registrado.
 */
@RestController
@RequestMapping("/api")
public class SaudeController {

    @GetMapping("/saude")
    public Map<String, Object> saude() {
        boolean bcRegistrado =
                Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) != null;
        return Map.of(
                "status", "ok",
                "aplicacao", "assinador-pdf",
                "bouncyCastle", bcRegistrado
        );
    }
}
