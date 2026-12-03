package com.pluralsight.custom;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    // Constructor
    public Topping(String name) {
        this.name = name;
    }

    // Methods
    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice(String size);

    @Override
    public String toString() {
        return "Topping{" +
                "name='" + name + '\'' +
                '}';
    }
}
