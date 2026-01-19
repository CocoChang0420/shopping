package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import com.moaaowu.shopping.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstimateOrderService {
    public static final long SHIPPING_FEE_CENT = 80_00L;
    private final ProductRepository productRepository;

    public long execute(Input input) {
        List<Long> productIds = input.items()
                .stream()
                .map(InputItem::productId)
                .toList();

        List<Product> products = productRepository.findByIds(productIds);

        long totalCent = input.items().stream()
                .mapToLong(i -> getProduct(products, i.productId()).getPrice().multiply(i.quantity()))
                .sum();

        long discountedTotal = totalCent;
        if (totalCent >= 2000_00L) {
            discountedTotal = totalCent * 8 / 10;
            return discountedTotal + SHIPPING_FEE_CENT;
        }

        if (totalCent >= 1000_00L) {
            discountedTotal = totalCent * 9 / 10;
        }

        if (discountedTotal < 1000_00L) {
            return discountedTotal + SHIPPING_FEE_CENT;
        }

        return discountedTotal;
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