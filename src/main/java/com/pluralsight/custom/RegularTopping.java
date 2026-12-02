package com.pluralsight.custom;

import java.math.BigDecimal;

public class RegularTopping extends Topping{
    // Constructor

    public RegularTopping(String name) {
        super(name);
    }

    // Methods

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.valueOf(0.00);
    }
}
