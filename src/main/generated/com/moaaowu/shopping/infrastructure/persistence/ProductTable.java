package com.moaaowu.shopping.infrastructure.persistence;

import javax.annotation.processing.Generated;

/**
 * ProductTable is a Querydsl bean type
 */
@Generated("com.querydsl.codegen.BeanSerializer")
public class ProductTable {

    public ProductTable() {
    }

    public ProductTable(java.sql.Timestamp createdAt, Long id, String name, Long priceCent, java.sql.Timestamp updatedAt) {
        this.createdAt = createdAt;
        this.id = id;
        this.name = name;
        this.priceCent = priceCent;
        this.updatedAt = updatedAt;
    }

    private java.sql.Timestamp createdAt;

    private Long id;

    private String name;

    private Long priceCent;

    private java.sql.Timestamp updatedAt;

    public java.sql.Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(java.sql.Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPriceCent() {
        return priceCent;
    }

    public void setPriceCent(Long priceCent) {
        this.priceCent = priceCent;
    }

    public java.sql.Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(java.sql.Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
         return "createdAt = " + createdAt + ", id = " + id + ", name = " + name + ", priceCent = " + priceCent + ", updatedAt = " + updatedAt;
    }

}

