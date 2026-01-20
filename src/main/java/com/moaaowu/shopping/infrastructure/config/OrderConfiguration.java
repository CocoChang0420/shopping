package com.moaaowu.shopping.infrastructure.config;

import com.moaaowu.shopping.order.domain.discount.Over1000DiscountStrategy;
import com.moaaowu.shopping.order.domain.discount.Over2000DiscountStrategy;
import com.moaaowu.shopping.order.domain.service.DiscountCalculator;
import com.moaaowu.shopping.order.domain.service.OrderPriceService;
import com.moaaowu.shopping.order.domain.service.ShippingFeeCalculator;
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

    @Bean
    public ShippingFeeCalculator shippingFeeCalculator() {
        return new ShippingFeeCalculator();
    }

    @Bean
    public OrderPriceService orderPriceService(DiscountCalculator discountCalculator, ShippingFeeCalculator shippingFeeCalculator) {
        return new OrderPriceService(discountCalculator, shippingFeeCalculator);
    }

}
