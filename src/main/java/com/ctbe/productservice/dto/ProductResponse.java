package com.ctbe.productservice.dto;

import com.ctbe.productservice.model.Product;

public class ProductResponse {
    private Long id;
    private String name;
    private double price;
    private int stockQty;
    private String category;

    public ProductResponse() {
    }

    public ProductResponse(Long id, String name, double price, int stockQty, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQty = stockQty;
        this.category = category;
    }

    public ProductResponse(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.price = product.getPrice();
        this.stockQty = product.getStockQty();
        this.category = product.getCategory();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQty() {
        return stockQty;
    }

    public String getCategory() {
        return category;
    }
}