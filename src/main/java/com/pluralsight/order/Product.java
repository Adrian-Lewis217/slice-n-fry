package com.pluralsight.order;

import java.math.BigDecimal;

public abstract class Product {
    private String size;

    // Constructor
    public Product(String size) {
        this.size = size;
    }

    // Abstract Method
    public abstract BigDecimal getPrice();
}
