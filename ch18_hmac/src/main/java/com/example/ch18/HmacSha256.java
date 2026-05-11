package com.example.ch18;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public final class HmacSha256 {

    private HmacSha256() {}

    private static final String ALGORITHM = "HmacSHA256";

    public static String compute(
            String secret, String payload) {
        try {
            Mac mac = Mac.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(
                secret.getBytes(StandardCharsets.UTF_8),
                ALGORITHM);
            mac.init(keySpec);
            byte[] digest = mac.doFinal(
                payload.getBytes(
                    StandardCharsets.UTF_8));
            return toHex(digest);
        } catch (NoSuchAlgorithmException
                 | InvalidKeyException e) {
            throw new RuntimeException(
                "HMAC computation failed", e);
        }
    }

    public static String toHex(byte[] bytes) {
        var sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(
                String.format("%02x", b & 0xFF));
        }
        return sb.toString();
    }

    public static boolean verify(
            String secret,
            String payload,
            String signature) {
        String expected = "sha256=" +
            compute(secret, payload);
        return constantTimeEquals(
            expected, signature);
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
