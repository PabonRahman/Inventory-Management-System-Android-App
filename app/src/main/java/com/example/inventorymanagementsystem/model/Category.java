package com.example.inventorymanagementsystem.model;

public class Category {
    private int id;
    private String name;
    private int productCount;

    public Category() {
    }

    public Category(String categoryName) {
        this.name = categoryName;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProductCount() {
        return productCount;
    }

    public void setProductCount(int productCount) {
        this.productCount = productCount;
    }
}