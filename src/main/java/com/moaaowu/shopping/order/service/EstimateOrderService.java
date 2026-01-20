package com.moaaowu.shopping.order.service;

import com.moaaowu.shopping.common.EntityNotFoundException;
import com.moaaowu.shopping.common.domain.Money;
import com.moaaowu.shopping.order.domain.CartItem;
import com.moaaowu.shopping.order.domain.ShoppingCart;
import com.moaaowu.shopping.order.domain.estimate.OrderEstimate;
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

    public OrderEstimate execute(EstimateOrderCommand estimateOrderCommand) {
        Map<Long, Product> products = getProducts(estimateOrderCommand.getProductIds());

        ShoppingCart shoppingCart = buildShoppingCart(estimateOrderCommand, products);

        Money subTotal = shoppingCart.total();
        Money discountedTotal = discountCalculator.calculate(shoppingCart);
        Money shippingFee = shippingFeeCalculator.calculate(discountedTotal, shoppingCart);

        return OrderEstimate.calculate(subTotal, shippingFee, discountedTotal);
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

    public record EstimateOrderCommand(List<OrderLineItem> items) {
        private List<Long> getProductIds() {
            return this.items()
                    .stream()
                    .map(OrderLineItem::productId)
                    .distinct()
                    .toList();
        }
    }

    public record OrderLineItem(Long productId, Integer quantity) {
        public OrderLineItem {
            if (productId == null || quantity <= 0) {
                throw new IllegalArgumentException("Invalid order line item: productId=" + productId + ", quantity=" + quantity);
            }
        }
    }

}