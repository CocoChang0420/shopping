package com.moaaowu.shopping.order.domain.model;

import com.moaaowu.shopping.common.domain.Money;
import lombok.Getter;

@Getter
public class CartItem {
    private final Money price;
    private final int quantity;

    private CartItem(Money price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public static CartItem create(Money price, int quantity) {
        if (price == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid cart item: price=" + price + ", quantity=" + quantity);
        }

        return new CartItem(price, quantity);
    }

    public Money subTotal() {
        return this.price.multiply(this.quantity);
    }
}
