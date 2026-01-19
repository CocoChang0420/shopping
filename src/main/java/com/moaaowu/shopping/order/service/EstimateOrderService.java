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


    private final ProductRepository productRepository;
    private final DiscountCalculator discountCalculator;
    private final ShippingFeeCalculator shippingFeeCalculator;

    public Money execute(Input input) {
        ShoppingCart shoppingCart = toShoppingCart(input);

        Money discountedTotal = discountCalculator.calculate(shoppingCart);

        Money shippingFee = shippingFeeCalculator.calculate(discountedTotal, shoppingCart);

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

    private Product requireProduct(Map<Long, Product> products, Long productId) {
        return Optional.ofNullable(products.get(productId))
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
    }

    private Money calculateShippingFee(Money discountedTotal, ShoppingCart shoppingCart) {

        return shippingFeeCalculator.calculate(discountedTotal, shoppingCart);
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