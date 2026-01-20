package com.moaaowu.shopping.order.domain.model;

import com.moaaowu.shopping.common.domain.Money;

import java.util.List;

public class ShoppingCart {
    private final List<CartItem> items;

    private ShoppingCart(List<CartItem> items) {
        this.items = items;
    }

    public static ShoppingCart create(List<CartItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Invalid shopping cart: items=" + items);
        }

        return new ShoppingCart(items);
    }

    public Money total() {
        return this.items.stream()
                .map(CartItem::subTotal)
                .reduce(Money.zero(), Money::add);
    }

    public int getItemCount() {
        return this.items.stream().mapToInt(CartItem::getQuantity).sum();
    }
}
