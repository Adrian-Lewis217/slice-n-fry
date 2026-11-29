package com.pluralsight.custom;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    // Constructor

    public Topping(String name) {
        this.name = name;
    }

    // Methods
    public abstract BigDecimal getPrice(String size);
}
