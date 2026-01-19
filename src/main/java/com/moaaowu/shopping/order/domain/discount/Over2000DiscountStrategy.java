package com.moaaowu.shopping.order.domain.discount;

import com.moaaowu.shopping.order.domain.Money;
import org.springframework.stereotype.Component;

@Component
public class Over2000DiscountStrategy implements DiscountStrategy {
    @Override
    public Money apply(Money originalPrice) {
        return originalPrice.applyPercentage(80);
    }

    @Override
    public boolean isApplicable(Money originalPrice) {
        return originalPrice.reaches(Money.ofCent(2000_00L));
    }

    @Override
    public int priority() {
        return 20;
    }
}
