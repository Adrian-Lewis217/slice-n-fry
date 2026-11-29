package com.pluralsight.custom;

import java.math.BigDecimal;

public class Cheese extends Topping{
    private boolean extra;

    // Constructor

    public Cheese(String name, boolean extra) {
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
