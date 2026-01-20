package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.CartItem;
import com.moaaowu.shopping.order.domain.ShoppingCart;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import com.moaaowu.shopping.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EstimateOrderService {
    private final ProductRepository productRepository;
    private final DiscountCalculator discountCalculator;
    private final ShippingFeeCalculator shippingFeeCalculator;

    public OrderEstimate execute(Input input) {
        Map<Long, Product> products = getProducts(input.getProductIds());

        ShoppingCart shoppingCart = buildShoppingCart(input, products);

        Money subTotal = shoppingCart.total();
        Money discountedTotal = discountCalculator.calculate(shoppingCart);
        Money shippingFee = shippingFeeCalculator.calculate(discountedTotal, shoppingCart);
        Money totalCost = discountedTotal.add(shippingFee);
        return new OrderEstimate(subTotal, shippingFee, subTotal.subtract(discountedTotal), totalCost);
    }

    private Map<Long, Product> getProducts(List<Long> productIds) {
        return productRepository.findByIds(productIds)
                .stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));
    }

    private ShoppingCart buildShoppingCart(Input input, Map<Long, Product> products) {
        List<CartItem> cartItems = input.items().stream()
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

    public record OrderEstimate(
            Money subTotal,
            Money shippingFee,
            Money discount,
            Money totalCost
    ) {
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