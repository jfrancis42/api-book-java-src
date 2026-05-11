package com.example.ch18;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HmacSha256Test {

    private static final String SECRET = "key";
    private static final String PAYLOAD =
        "The quick brown fox jumps over the lazy dog";

    @Test
    void computesDigestOf64HexChars() {
        String digest =
            HmacSha256.compute(SECRET, PAYLOAD);

        assertThat(digest).hasSize(64);
        assertThat(digest).matches("[0-9a-f]+");
    }

    @Test
    void sameInputProducesSameDigest() {
        String d1 = HmacSha256.compute(
            SECRET, PAYLOAD);
        String d2 = HmacSha256.compute(
            SECRET, PAYLOAD);
        assertThat(d1).isEqualTo(d2);
    }

    @Test
    void differentPayloadProducesDifferentDigest() {
        String d1 = HmacSha256.compute(
            SECRET, "payload1");
        String d2 = HmacSha256.compute(
            SECRET, "payload2");
        assertThat(d1).isNotEqualTo(d2);
    }

    @Test
    void verifyAcceptsValidSignature() {
        String body = "{\"action\":\"opened\"}";
        String sig = "sha256=" +
            HmacSha256.compute("mysecret", body);

        assertThat(
            HmacSha256.verify("mysecret", body, sig))
            .isTrue();
    }

    @Test
    void verifyRejectsInvalidSignature() {
        assertThat(
            HmacSha256.verify(
                "mysecret",
                "{\"action\":\"opened\"}",
                "sha256=invalid"))
            .isFalse();
    }

    @Test
    void verifyRejectsWrongSecret() {
        String body = "{\"action\":\"opened\"}";
        String sig = "sha256=" +
            HmacSha256.compute("wrongsecret", body);

        assertThat(
            HmacSha256.verify(
                "correct-secret", body, sig))
            .isFalse();
    }

    @Test
    void hexEncodesCorrectly() {
        byte[] bytes = {
            0, 1, 15, 16, (byte) 255};
        assertThat(HmacSha256.toHex(bytes))
            .isEqualTo("00010f10ff");
    }
}
