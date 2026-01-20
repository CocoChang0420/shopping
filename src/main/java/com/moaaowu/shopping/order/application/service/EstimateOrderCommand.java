package com.moaaowu.shopping.order.application.service;

import java.util.List;

public record EstimateOrderCommand(List<OrderLineItem> items) {
    public List<Long> getProductIds() {
        return this.items()
                .stream()
                .map(OrderLineItem::productId)
                .distinct()
                .toList();
    }

    public record OrderLineItem(Long productId, Integer quantity) {
        public OrderLineItem {
            if (productId == null || quantity <= 0) {
                throw new IllegalArgumentException("Invalid order line item: productId=" + productId + ", quantity=" + quantity);
            }
        }
    }
}
