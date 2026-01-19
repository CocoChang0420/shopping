package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.product.Product;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstimateOrderService {
    private final ProductRepository productRepository;

    public long execute(Input input) {
        List<Long> productIds = input.items()
                .stream()
                .map(InputItem::productId)
                .toList();

        List<Product> products = productRepository.findByIds(productIds);

        long sum = input.items().stream()
                .mapToLong(i -> getProduct(products, i.productId()).getPriceCent() * i.quantity())
                .sum();

        if (sum >= 1000) {
            return ((long) (sum * 0.9));
        }

        return sum;
    }

    private Product getProduct(List<Product> products, Long productId) {
        return products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
    }

    public record Input(List<InputItem> items) {
    }

    public record InputItem(Long productId, Integer quantity) {
    }

}