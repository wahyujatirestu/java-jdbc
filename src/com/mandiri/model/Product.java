package com.mandiri.model;

public class Product {
    private Integer productId, productPrice, stock, store_id;
    private String productName;

    public Product(Integer productId, Integer productPrice, Integer stock, String productName) {
        this.productId = productId;
        this.productPrice = productPrice;
        this.stock = stock;
        this.productName = productName;
        this.store_id = store_id;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productPrice=" + productPrice +
                ", stock=" + stock +
                ", store_id=" + store_id +
                ", productName='" + productName + '\'' +
                '}';
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Integer getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Integer productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getStore_id() {
        return store_id;
    }

    public void setStore_id(Integer store_id) {
        this.store_id = store_id;
    }
}
