package com.moaaowu.shopping.order.domain.discount;

import com.moaaowu.shopping.common.domain.Money;

public interface DiscountStrategy {
    Money apply(Money originalPrice);

    boolean isApplicable(Money originalPrice);

    int priority();
}
