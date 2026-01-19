package com.moaaowu.shopping.product.domain;

import com.moaaowu.shopping.common.domain.Money;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter(AccessLevel.PRIVATE)
public class Product {
    private Long id;
    private String name;
    private Money price;

    public static Product create(long id, String name, long priceCent) {
        if (id == 0 || name == null || priceCent == 0) {
            throw new IllegalArgumentException("Invalid product: id=" + id + ", name=" + name + ", priceCent=" + priceCent);
        }

        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setPrice(Money.ofCent(priceCent));
        return product;
    }

    public static Product restore(long id, String name, long priceCent) {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setPrice(Money.ofCent(priceCent));
        return product;
    }
}
