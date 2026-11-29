package com.pluralsight.custom;

import java.math.BigDecimal;

public class Meat extends Topping{
    private boolean extra;

    // Constructor

    public Meat(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    // Methods

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;
    }
}
