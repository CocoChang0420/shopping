package com.moaaowu.shopping.product.adapter;

import com.moaaowu.shopping.infrastructure.querydsl.ProductTable;
import com.moaaowu.shopping.infrastructure.querydsl.QProduct;
import com.moaaowu.shopping.product.domain.Product;
import com.moaaowu.shopping.product.domain.ProductRepository;
import com.querydsl.sql.SQLQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
@Transactional
public class ProductRepositoryImpl implements ProductRepository {
    private final SQLQueryFactory queryFactory;

    @Override
    public void save(Product product) {
        ProductTable dto = new ProductTable();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPriceCent(product.getPrice().cent());

        queryFactory.insert(QProduct.product)
                .populate(dto)
                .execute();
    }

    @Override
    public List<Product> findByIds(List<Long> ids) {
        QProduct product = QProduct.product;

        List<ProductTable> dtos = queryFactory.selectFrom(product)
                .where(product.id.in(ids))
                .fetch();

        return dtos.stream()
                .map(ProductRepositoryImpl::toEntity)
                .toList();
    }

    private static Product toEntity(ProductTable dto) {
        return Product.restore(dto.getId(), dto.getName(), dto.getPriceCent());
    }
}
