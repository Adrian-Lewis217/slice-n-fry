package com.pluralsight.custom;

import java.math.BigDecimal;

public class Sauce extends Topping{
    // Constructor
    public Sauce(String name) {
        super(name);
    }

    // Method
    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.valueOf(0.00);
    }
}
