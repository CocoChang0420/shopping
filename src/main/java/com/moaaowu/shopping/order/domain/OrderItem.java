package com.moaaowu.shopping.order.domain;

import lombok.Getter;

@Getter
public class OrderItem {
    private final Money price;
    private final int quantity;

    private OrderItem(Money price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public static OrderItem create(Money price, int quantity) {
        if (price == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid order item: price=" + price + ", quantity=" + quantity);
        }

        return new OrderItem(price, quantity);
    }

    public Money subTotal() {
        return this.price.multiply(this.quantity);
    }
}
