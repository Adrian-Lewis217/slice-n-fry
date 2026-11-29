package com.pluralsight.product;

import com.pluralsight.order.Product;

import java.math.BigDecimal;

public class Drink extends Product {
    private String flavor;

    // Constructor

    public Drink(String size, String flavor) {
        super(size);
        this.flavor = flavor;
    }

    // Methods
    public String getSize(){
        return null;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
