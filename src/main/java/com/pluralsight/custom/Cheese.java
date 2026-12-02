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
        BigDecimal price = BigDecimal.ZERO;
        // calculate the price of the cheese and if extra add addition fee
        try {
            switch (size) {
                case "Personal 8" -> {
                    price = BigDecimal.valueOf(0.75);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(0.75).add(BigDecimal.valueOf(0.30));
                    }
                }
                case "Medium 12" -> {
                    price = BigDecimal.valueOf(1.50);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(1.50).add(BigDecimal.valueOf(0.60));
                    }
                }
                case "Large 16" -> {
                    price = BigDecimal.valueOf(2.25);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(2.25).add(BigDecimal.valueOf(0.90));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return price;
    }

    @Override
    public String toString() {
        return "Cheese{" +
                "extra=" + extra +
                '}';
    }
}
