package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.order.domain.CartItem;
import com.moaaowu.shopping.order.domain.Money;
import com.moaaowu.shopping.order.domain.ShoppingCart;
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

        List<CartItem> cartItems = input.items().stream()
                .map(item -> {
                    Product product = requireProduct(products, item.productId());
                    return CartItem.create(product.getPrice(), item.quantity());
                })
                .toList();

        ShoppingCart shoppingCart = ShoppingCart.create(cartItems);
        Money totalCent = shoppingCart.total();
        Money discountedTotal = totalCent;
        if (totalCent.reaches(Money.ofCent(2000_00L))) {
            discountedTotal = totalCent.applyPercentage(80);
        } else if (totalCent.reaches(Money.ofCent(1000_00L))) {
            discountedTotal = totalCent.applyPercentage(90);
        }

        if (!discountedTotal.reaches(Money.ofCent(1000_00L)) && shoppingCart.getItemCount() < 3) {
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