package com.yogesh.model;

public class Product {
    
    private int productId;
    private String productName;
    private double productPrice;

    public Product() {
    }

    public Product(int productId, String productName, double productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "productId=" + productId + " productName=" + productName + " productPrice=" + productPrice;
    }

    @Override
    public boolean equals(Object obj) {
        Product p = (Product) obj;
        if (this.productId == p.productId) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + productId;
        return result;
    }
}