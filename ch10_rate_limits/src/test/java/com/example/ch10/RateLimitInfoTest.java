package com.example.ch10;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RateLimitInfoTest {

    @Test
    void detectsExhausted() {
        long futureReset =
            System.currentTimeMillis() / 1000 + 3600;
        var info = new RateLimitInfo(
            5000, 0, futureReset, 5000);

        assertThat(info.isExhausted()).isTrue();
        assertThat(info.isLow(10)).isTrue();
    }

    @Test
    void detectsLowButNotExhausted() {
        long futureReset =
            System.currentTimeMillis() / 1000 + 3600;
        var info = new RateLimitInfo(
            5000, 5, futureReset, 4995);

        assertThat(info.isExhausted()).isFalse();
        assertThat(info.isLow(10)).isTrue();
    }

    @Test
    void secondsUntilResetIsPositive() {
        long futureReset =
            System.currentTimeMillis() / 1000 + 300;
        var info = new RateLimitInfo(
            5000, 100, futureReset, 4900);

        assertThat(info.secondsUntilReset())
            .isGreaterThan(0)
            .isLessThanOrEqualTo(300);
    }

    @Test
    void secondsUntilResetIsZeroForPastReset() {
        long pastReset =
            System.currentTimeMillis() / 1000 - 10;
        var info = new RateLimitInfo(
            5000, 0, pastReset, 5000);

        assertThat(info.secondsUntilReset()).isEqualTo(0);
    }

    @Test
    void notLowWhenAboveThreshold() {
        long futureReset =
            System.currentTimeMillis() / 1000 + 3600;
        var info = new RateLimitInfo(
            5000, 100, futureReset, 4900);

        assertThat(info.isLow(10)).isFalse();
        assertThat(info.isExhausted()).isFalse();
    }
}
