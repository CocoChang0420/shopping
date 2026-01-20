package com.moaaowu.shopping.order.adapter;

import com.moaaowu.shopping.order.application.dto.OrderEstimate;
import com.moaaowu.shopping.order.application.service.EstimateOrderCommand;
import com.moaaowu.shopping.order.application.service.EstimateOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EstimateOrderController {
    private final EstimateOrderService estimateOrderService;

    @PostMapping("/orders/estimate")
    public Response estimateOrderCost(@RequestBody Request request) {
        OrderEstimate estimate = estimateOrderService.execute(request.toCommand());

        return new Response(
                estimate.subTotal().getDollars(),
                estimate.shippingFee().getDollars(),
                estimate.discount().getDollars(),
                estimate.totalCost().getDollars()
        );
    }

    public record Request(List<Item> items) {
        public EstimateOrderCommand toCommand() {
            return new EstimateOrderCommand(
                    items().stream()
                            .map(i -> new EstimateOrderCommand.OrderLineItem(i.productId(), i.quantity()))
                            .toList()
            );
        }
    }

    public record Item(Long productId, Integer quantity) {
    }

    public record Response(long subTotal, long shippingFee, long discount, long totalCost) {
    }

}
