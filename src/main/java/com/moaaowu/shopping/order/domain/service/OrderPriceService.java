package com.moaaowu.shopping.order.domain.service;

import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.model.OrderPrice;
import com.moaaowu.shopping.order.domain.model.ShoppingCart;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class OrderPriceService {
    private final DiscountCalculator discountCalculator;
    private final ShippingFeeCalculator shippingFeeCalculator;

    public OrderPrice calculate(ShoppingCart shoppingCart) {
        Money subTotal = shoppingCart.total();
        Money discountedTotal = discountCalculator.calculate(shoppingCart);
        Money shippingFee = shippingFeeCalculator.calculate(discountedTotal, shoppingCart);

        return new OrderPrice(subTotal, shippingFee, discountedTotal);
    }
}