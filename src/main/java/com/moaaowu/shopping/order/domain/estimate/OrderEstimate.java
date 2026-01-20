package com.moaaowu.shopping.order.domain.estimate;

import com.moaaowu.shopping.common.domain.Money;

public record OrderEstimate(
        Money subTotal,
        Money shippingFee,
        Money discount,
        Money totalCost
) {
}