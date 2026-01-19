package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.order.domain.Money;
import com.moaaowu.shopping.order.domain.OrderDraft;
import com.moaaowu.shopping.order.domain.OrderItem;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import com.moaaowu.shopping.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EstimateOrderService {
    public static final long SHIPPING_FEE_CENT = 80_00L;
    private final ProductRepository productRepository;

    public Money execute(Input input) {
        Map<Long, Product> products = productRepository.findByIds(input.getProductIds())
                .stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        List<OrderItem> orderItems = input.items().stream()
                .map(item -> {
                    Product product = requireProduct(products, item.productId());
                    return OrderItem.create(product.getPrice(), item.quantity());
                })
                .toList();

        OrderDraft orderDraft = OrderDraft.create(orderItems);
        Money totalCent = orderDraft.calculateTotal();
        Money discountedTotal1 = totalCent;
        if (totalCent.reaches(Money.ofCent(2000_00L))) {
            discountedTotal1 = totalCent.applyPercentage(80);
        } else if (totalCent.reaches(Money.ofCent(1000_00L))) {
            discountedTotal1 = totalCent.applyPercentage(90);
        }

        Money discountedTotal = discountedTotal1;

        if (!discountedTotal.reaches(Money.ofCent(1000_00L)) && orderDraft.getItemCount() < 3) {
            return discountedTotal.add(Money.ofCent(SHIPPING_FEE_CENT));
        }

        return discountedTotal;
    }

    private Product requireProduct(Map<Long, Product> products, Long productId) {
        return Optional.ofNullable(products.get(productId))
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
    }

    public record Input(List<InputItem> items) {
        private List<Long> getProductIds() {
            return this.items()
                    .stream()
                    .map(InputItem::productId)
                    .distinct()
                    .toList();
        }
    }

    public record InputItem(Long productId, Integer quantity) {
    }

}