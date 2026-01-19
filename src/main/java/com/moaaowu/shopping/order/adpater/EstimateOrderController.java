package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.product.Product;
import com.moaaowu.shopping.product.adapter.ProductRepository;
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
    private final ProductRepository productRepository;


    @PostMapping("/orders/estimate")
    public ResponseEntity<Response> estimateOrderCost(@RequestBody Request request) {

        List<Long> productIds = request.items()
                .stream()
                .map(Item::productId)
                .toList();

        List<Product> products = productRepository.findByIds(productIds);

        long totalCent = request.items.stream()
                .mapToLong(i -> getProduct(products, i.productId).getPriceCent() * i.quantity())
                .sum();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Response.of(totalCent));
    }

    private Product getProduct(List<Product> products, Long productId) {
        return products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow();
    }

    public record Request(List<Item> items) {
    }

    public record Item(Long productId, Integer quantity) {
    }

    public record Response(long totalCost) {
        public static Response of(long totalCostCent) {
            return new Response(totalCostCent / 100);
        }
    }

}
