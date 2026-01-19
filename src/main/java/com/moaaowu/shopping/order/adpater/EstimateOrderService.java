package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.order.domain.Money;
import com.moaaowu.shopping.order.domain.OrderDraft;
import com.moaaowu.shopping.order.domain.OrderItem;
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

        List<OrderItem> orderItems = input.items().stream()
                .map(item -> {
                    Product product = getProduct(products, item.productId);
                    return OrderItem.create(product.getPrice(), item.quantity);
                })
                .toList();

        OrderDraft orderDraft = OrderDraft.create(orderItems);

        Money totalCent = orderDraft.calculateTotal();

        Money discountedTotal = totalCent;
        if (totalCent.reaches(Money.ofCent(2000_00L))) {
            discountedTotal = totalCent.applyPercentage(80);
        } else if (totalCent.reaches(Money.ofCent(1000_00L))) {
            discountedTotal = totalCent.applyPercentage(90);
        }

        if (!discountedTotal.reaches(Money.ofCent(1000_00L))) {
            return discountedTotal.add(Money.ofCent(SHIPPING_FEE_CENT)).cent();
        }

        return discountedTotal.cent();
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