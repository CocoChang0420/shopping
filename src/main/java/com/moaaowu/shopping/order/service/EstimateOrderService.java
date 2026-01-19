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
    private static final long SHIPPING_FEE_CENT = 80_00L;
    private static final Money FREE_SHIPPING_THRESHOLD = Money.ofCent(1000_00L);
    private static final int FREE_SHIPPING_ITEM_COUNT = 3;

    private final ProductRepository productRepository;
    private final DiscountCalculator discountCalculator;

    public Money execute(Input input) {
        ShoppingCart shoppingCart = toShoppingCart(input);

        Money discountedTotal = discountCalculator.calculate(shoppingCart);

        Money shippingFee = calculateShippingFee(discountedTotal, shoppingCart);

        return discountedTotal.add(shippingFee);
    }

    private ShoppingCart toShoppingCart(Input input) {
        Map<Long, Product> products = productRepository.findByIds(input.getProductIds())
                .stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        List<CartItem> cartItems = input.items().stream()
                .map(item -> {
                    Product product = requireProduct(products, item.productId());
                    return CartItem.create(product.getPrice(), item.quantity());
                })
                .toList();

        return ShoppingCart.create(cartItems);
    }

    private Money calculateShippingFee(Money discountedTotal, ShoppingCart shoppingCart) {
        if (discountedTotal.reaches(FREE_SHIPPING_THRESHOLD) ||
                shoppingCart.getItemCount() >= FREE_SHIPPING_ITEM_COUNT) {
            return Money.zero();
        }

        return Money.ofCent(SHIPPING_FEE_CENT);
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