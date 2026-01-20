package com.moaaowu.shopping.order.domain.estimate;

import com.moaaowu.shopping.common.domain.Money;
import lombok.Getter;

@Getter
public class OrderEstimate {
    private final Money subTotal;
    private final Money shippingFee;
    private final Money discount;
    private final Money totalCost;

    private OrderEstimate(Money subTotal, Money shippingFee, Money discount, Money totalCost) {
        this.subTotal = subTotal;
        this.shippingFee = shippingFee;
        this.discount = discount;
        this.totalCost = totalCost;
    }

    public static OrderEstimate calculate(Money subTotal, Money shippingFee, Money discounted) {
        return new OrderEstimate(subTotal,
                                 shippingFee,
                                 subTotal.subtract(discounted),
                                 discounted.add(shippingFee));
    }
}