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

    @Test
    void subtract_should_throw_when_result_negative() {
        Money money = Money.ofCent(100);
        assertThrows(IllegalArgumentException.class, () -> money.subtract(Money.ofCent(200)));
    }

    @Test
    void applyPercentage_should_handle_rounding() {
        Money money = Money.ofCent(999);
        Money result = money.applyPercentage(90);
        assertThat(result.cent()).isEqualTo(899);
    }

}
