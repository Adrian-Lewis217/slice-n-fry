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
        BigDecimal price = BigDecimal.ZERO;
        // calculate the price of the meat and if extra add addition fee
        try {
            switch (size) {
                case "Personal 8" -> {
                    price = BigDecimal.valueOf(1.00);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(1.00).add(BigDecimal.valueOf(0.50));
                    }
                }
                case "Medium 12" -> {
                    price = BigDecimal.valueOf(2.00);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(2.00).add(BigDecimal.valueOf(1.00));
                    }
                }
                case "Large 16" -> {
                    price = BigDecimal.valueOf(3.00);
                    if (isExtra()) {
                        price = BigDecimal.valueOf(3.00).add(BigDecimal.valueOf(1.50));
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
        return "Meat{" +
                "extra=" + extra +
                '}';
    }
}
