package com.moaaowu.shopping.order.domain;

public record Money(long cent) {
    public static Money zero() {
        return new Money(0);
    }

    public static Money ofCent(long cent) {
        if (cent < 0) {
            throw new IllegalArgumentException("cent must >= 0 cent: %d".formatted(cent));
        }

        return new Money(cent);
    }

    public long getDollars() {
        return cent / 100;
    }

    public Money multiply(int factor) {
        return new Money(cent * factor);
    }

    public Money add(Money money) {
        return new Money(cent + money.cent);
    }
}
