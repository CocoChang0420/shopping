package com.moaaowu.shopping.product.domain;

import java.util.List;

public interface ProductRepository {
    void save(Product product);

    List<Product> findByIds(List<Long> ids);
}
