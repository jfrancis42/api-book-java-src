package com.example.ch20;

import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Service
public class WebhookVerifier {

    private final String secret;

    public WebhookVerifier(WebhookProperties props) {
        this.secret = props.secret();
    }

    public boolean verify(
            String body, String signatureHeader) {
        if (signatureHeader == null
                || !signatureHeader.startsWith(
                    "sha256=")) {
            return false;
        }
        String expected = "sha256=" +
            hmac(secret, body);
        return constantTimeEquals(
            expected, signatureHeader);
    }

    private static String hmac(
            String secret, String payload) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(
                secret.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256"));
            byte[] digest = mac.doFinal(
                payload.getBytes(
                    StandardCharsets.UTF_8));
            var sb = new StringBuilder(
                digest.length * 2);
            for (byte b : digest) {
                sb.append(
                    String.format("%02x", b & 0xFF));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException
                 | InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean constantTimeEquals(
            String a, String b) {
        if (a.length() != b.length()) return false;
        int result = 0;
        for (int i = 0; i < a.length(); i++) {
            result |= a.charAt(i) ^ b.charAt(i);
        }
        return result == 0;
    }
}
