package com.moaaowu.shopping.order.domain.model;

import com.moaaowu.shopping.common.domain.Money;

public record OrderPrice(
        Money subTotal,
        Money shippingFee,
        Money discountedTotal
) {
    public Money getGrandTotal() {
        return shippingFee.add(discountedTotal);
    }

    public Money getDiscount() {
        return subTotal.subtract(discountedTotal);
    }
}


