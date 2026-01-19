package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.ShoppingCart;
import com.moaaowu.shopping.order.domain.discount.DiscountStrategy;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DiscountCalculator {
    private final List<DiscountStrategy> strategies;

    public DiscountCalculator(List<DiscountStrategy> strategies) {
        this.strategies = strategies.stream()
                .sorted(Comparator.comparingInt(DiscountStrategy::priority).reversed())
                .toList();
    }


    public Money calculate(ShoppingCart shoppingCart) {
        Money total = shoppingCart.total();

        return strategies.stream()
                .filter(strategy -> strategy.isApplicable(total))
                .findFirst()
                .map(strategy -> strategy.apply(total))
                .orElse(total);
    }
}