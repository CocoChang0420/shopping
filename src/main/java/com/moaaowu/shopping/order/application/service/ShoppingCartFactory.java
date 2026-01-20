package com.moaaowu.shopping.order.application.service;

import com.moaaowu.shopping.common.exception.EntityNotFoundException;
import com.moaaowu.shopping.order.domain.model.CartItem;
import com.moaaowu.shopping.order.domain.model.ShoppingCart;
import com.moaaowu.shopping.product.domain.Product;
import com.moaaowu.shopping.product.domain.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ShoppingCartFactory {
    private final ProductRepository productRepository;


    public ShoppingCart createFrom(EstimateOrderCommand estimateOrderCommand) {
        Map<Long, Product> products = getProducts(estimateOrderCommand.getProductIds());

        return buildShoppingCart(estimateOrderCommand, products);
    }

    private Map<Long, Product> getProducts(List<Long> productIds) {
        return productRepository.findByIds(productIds)
                .stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));
    }


    private ShoppingCart buildShoppingCart(EstimateOrderCommand estimateOrderCommand, Map<Long, Product> products) {
        List<CartItem> cartItems = estimateOrderCommand.items().stream()
                .map(item -> {
                    Product product = requireProduct(products, item.productId());
                    return CartItem.create(product.getPrice(), item.quantity());
                })
                .toList();

        return ShoppingCart.create(cartItems);
    }

    private Product requireProduct(Map<Long, Product> products, Long productId) {
        Product product = products.get(productId);
        if (product == null) {
            throw new EntityNotFoundException("Product not found: " + productId);
        }
        return product;
    }

}