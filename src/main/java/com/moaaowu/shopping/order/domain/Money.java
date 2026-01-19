package com.moaaowu.shopping.order.domain;

public record Money(long cent) {
    public static Money ofCent(long cent) {
        if (cent < 0) {
            throw new IllegalArgumentException("cent must >= 0 cent: %d".formatted(cent));
        }

        return new Money(cent);
    }

    public long getDollars() {
        return cent / 100;
    }

    public long multiply(int factor) {
        return cent * factor;
    }
}
