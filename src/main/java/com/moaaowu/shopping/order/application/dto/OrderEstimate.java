package com.moaaowu.shopping.order.application.dto;

import com.moaaowu.shopping.common.domain.Money;

public record OrderEstimate(
        Money subTotal,
        Money shippingFee,
        Money discount,
        Money totalCost
) {
}