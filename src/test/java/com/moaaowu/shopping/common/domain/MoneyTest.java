package com.moaaowu.shopping.common.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {

    @Test
    void should_create_money_with_positive_or_zero_cent() {
        assertThat(Money.ofCent(100).getDollars()).isEqualTo(1);
        assertThat(Money.ofCent(0).getDollars()).isZero();
    }

    @Test
    void should_throw_exception_when_cent_is_negative() {
        assertThrows(IllegalArgumentException.class, () -> Money.ofCent(-1));
    }
}
