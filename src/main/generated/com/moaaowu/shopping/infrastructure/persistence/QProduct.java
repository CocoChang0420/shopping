package com.moaaowu.shopping.infrastructure.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;

import com.querydsl.sql.ColumnMetadata;
import java.sql.Types;




/**
 * QProduct is a Querydsl query type for ProductTable
 */
@Generated("com.querydsl.sql.codegen.MetaDataSerializer")
public class QProduct extends com.querydsl.sql.RelationalPathBase<ProductTable> {

    private static final long serialVersionUID = 573161187;

    public static final QProduct product = new QProduct("product");

    public final DateTimePath<java.sql.Timestamp> createdAt = createDateTime("createdAt", java.sql.Timestamp.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> priceCent = createNumber("priceCent", Long.class);

    public final DateTimePath<java.sql.Timestamp> updatedAt = createDateTime("updatedAt", java.sql.Timestamp.class);

    public final com.querydsl.sql.PrimaryKey<ProductTable> primary = createPrimaryKey(id);

    public QProduct(String variable) {
        super(ProductTable.class, forVariable(variable), "null", "product");
        addMetadata();
    }

    public QProduct(String variable, String schema, String table) {
        super(ProductTable.class, forVariable(variable), schema, table);
        addMetadata();
    }

    public QProduct(String variable, String schema) {
        super(ProductTable.class, forVariable(variable), schema, "product");
        addMetadata();
    }

    public QProduct(Path<? extends ProductTable> path) {
        super(path.getType(), path.getMetadata(), "null", "product");
        addMetadata();
    }

    public QProduct(PathMetadata metadata) {
        super(ProductTable.class, metadata, "null", "product");
        addMetadata();
    }

    public void addMetadata() {
        addMetadata(createdAt, ColumnMetadata.named("created_at").withIndex(4).ofType(Types.TIMESTAMP).withSize(19).notNull());
        addMetadata(id, ColumnMetadata.named("id").withIndex(1).ofType(Types.BIGINT).withSize(19).notNull());
        addMetadata(name, ColumnMetadata.named("name").withIndex(2).ofType(Types.VARCHAR).withSize(100).notNull());
        addMetadata(priceCent, ColumnMetadata.named("priceCent").withIndex(3).ofType(Types.BIGINT).withSize(19).notNull());
        addMetadata(updatedAt, ColumnMetadata.named("updated_at").withIndex(5).ofType(Types.TIMESTAMP).withSize(19).notNull());
    }

}

