package com.pluralsight.product;

import com.pluralsight.order.Product;

import java.math.BigDecimal;

public class FriedFood extends Product {
    private String type;

    // Constructor
    public FriedFood(String size, String type) {
        super(size);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Methods
    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;

        // calculate the price of the Drink
        try {
            price = switch (size) {
                case "Small" -> BigDecimal.valueOf(0.00);
                case "Medium" -> BigDecimal.valueOf(1.50);
                case "Large" -> BigDecimal.valueOf(2.00);
                default -> price;
            };
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return price;
    }

    @Override
    public String toString() {
        return "FriedFood{" +
                "type='" + type + '\'' +
                '}';
    }
}

