package com.moaaowu.shopping.order.domain;

import java.util.List;


public class OrderDraft {
    private final List<OrderItem> items;

    private OrderDraft(List<OrderItem> items) {
        this.items = items;
    }

    public static OrderDraft create(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Invalid order draft: items=" + items);
        }

        return new OrderDraft(items);
    }

    public Money calculateTotal() {
        return this.items.stream()
                .map(OrderItem::subTotal)
                .reduce(Money.zero(), Money::add);
    }

    public int getItemCount() {
        return this.items.stream().mapToInt(OrderItem::getQuantity).sum();
    }
}
