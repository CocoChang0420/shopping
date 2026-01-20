package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.order.service.EstimateOrderService;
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
        EstimateOrderService.OrderEstimate estimate = estimateOrderService.execute(request.toInput());
        return new Response(
                estimate.subTotal().getDollars(),
                estimate.shippingFee().getDollars(),
                estimate.discount().getDollars(),
                estimate.totalCost().getDollars()
        );
    }

    public record Request(List<Item> items) {
        public EstimateOrderService.Input toInput() {
            return new EstimateOrderService.Input(
                    items().stream()
                            .map(i -> new EstimateOrderService.InputItem(i.productId(), i.quantity()))
                            .toList()
            );
        }
    }

    public record Item(Long productId, Integer quantity) {
    }

    public record Response(long subTotal, long shippingFee, long discount, long totalCost) {
    }

}
