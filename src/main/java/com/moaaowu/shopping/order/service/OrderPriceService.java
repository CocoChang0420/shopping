package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.ShoppingCart;
import com.moaaowu.shopping.order.domain.estimate.OrderEstimate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderPriceService {
    private final DiscountCalculator discountCalculator;
    private final ShippingFeeCalculator shippingFeeCalculator;

    public OrderEstimate calculate(ShoppingCart shoppingCart) {
        Money subTotal = shoppingCart.total();
        Money discountedTotal = discountCalculator.calculate(shoppingCart);
        Money shippingFee = shippingFeeCalculator.calculate(discountedTotal, shoppingCart);

        return OrderEstimate.calculate(subTotal, shippingFee, discountedTotal);
    }
}