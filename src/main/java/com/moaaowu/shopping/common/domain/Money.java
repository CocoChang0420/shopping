package com.moaaowu.shopping.common.domain;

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

    public Money subtract(Money discountedTotal) {
        long cent = this.cent - discountedTotal.cent;
        if (cent < 0) {
            throw new IllegalArgumentException("Result must be positive");
        }

        return new Money(cent);
    }

    public Money applyPercentage(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("percent must be between 0 and 100");
        }

        return new Money(this.cent * percent / 100);
    }

    public boolean reaches(Money other) {
        return this.cent >= other.cent;
    }

}
