package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.common.ApiResponse;
import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.order.domain.Money;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EstimateOrderController {
    private final EstimateOrderService estimateOrderService;

    @PostMapping("/orders/estimate")
    public ResponseEntity<ApiResponse<Response>> estimateOrderCost(@RequestBody Request request) {

        Money total;
        try {
            total = estimateOrderService.execute(request.toInput());
        } catch (EntityNotFoundException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(new Response(total.getDollars())));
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

    public record Response(long totalCost) {
    }

}
