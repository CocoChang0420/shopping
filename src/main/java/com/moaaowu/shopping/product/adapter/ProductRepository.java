package com.moaaowu.shopping.product.adapter;

import com.moaaowu.shopping.product.Product;

import java.util.List;

public interface ProductRepository {
    void save(Product product);

    List<Product> findByIds(List<Long> ids);
}
