package com.moaaowu.shopping.infrastructure.config;

import com.moaaowu.shopping.order.domain.discount.Over1000DiscountStrategy;
import com.moaaowu.shopping.order.domain.discount.Over2000DiscountStrategy;
import com.moaaowu.shopping.order.service.DiscountCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OrderConfiguration {

    @Bean
    public DiscountCalculator discountCalculator() {
        return new DiscountCalculator(List.of(
                new Over1000DiscountStrategy(),
                new Over2000DiscountStrategy()
        ));
    }
}
