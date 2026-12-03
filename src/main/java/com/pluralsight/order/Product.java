package com.pluralsight.order;

import java.math.BigDecimal;

public abstract class Product {
    private String size;

    // Constructor
    public Product(String size) {
        this.size = size;
    }

    public Product() {
    }

    // Methods
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    // Abstract Method
    public abstract BigDecimal getPrice(String size);

    @Override
    public String toString() {
        return "Product{" +
                "size='" + size + '\'' +
                '}';
    }
}
