package com.moaaowu.shopping.order.application.service;

import com.moaaowu.shopping.order.application.dto.OrderEstimate;
import com.moaaowu.shopping.order.domain.model.OrderPrice;
import com.moaaowu.shopping.order.domain.model.ShoppingCart;
import com.moaaowu.shopping.order.domain.service.OrderPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstimateOrderService {
    private final OrderPriceService orderPriceService;
    private final ShoppingCartFactory shoppingCartFactory;

    public OrderEstimate execute(EstimateOrderCommand estimateOrderCommand) {
        ShoppingCart shoppingCart = shoppingCartFactory.createFrom(estimateOrderCommand);

        OrderPrice orderPrice = orderPriceService.calculate(shoppingCart);

        return new OrderEstimate(orderPrice.subTotal(),
                                 orderPrice.shippingFee(),
                                 orderPrice.getDiscount(),
                                 orderPrice.getGrandTotal());
    }
}