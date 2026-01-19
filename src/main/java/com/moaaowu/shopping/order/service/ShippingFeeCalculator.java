package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.ShoppingCart;
import org.springframework.stereotype.Service;

@Service
public class ShippingFeeCalculator {
    private static final long SHIPPING_FEE_CENT = 80_00L;
    private static final Money FREE_SHIPPING_THRESHOLD = Money.ofCent(1000_00L);
    private static final int FREE_SHIPPING_ITEM_COUNT = 3;

    public Money calculate(Money discountedTotal, ShoppingCart shoppingCart) {
        if (reachFreeShippingThreshold(discountedTotal, shoppingCart)) {
            return Money.zero();
        }

        return Money.ofCent(SHIPPING_FEE_CENT);
    }

    private static boolean reachFreeShippingThreshold(Money discountedTotal, ShoppingCart shoppingCart) {
        return discountedTotal.reaches(FREE_SHIPPING_THRESHOLD) ||
                shoppingCart.getItemCount() >= FREE_SHIPPING_ITEM_COUNT;
    }
}