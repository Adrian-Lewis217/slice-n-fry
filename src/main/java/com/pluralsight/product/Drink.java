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

    public String getFlavor() {
        return flavor;
    }

    // Methods
    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;

        // calculate the price of the Drink
        try {
            price = switch (size) {
                case "Small" -> BigDecimal.valueOf(2.00);
                case "Medium" -> BigDecimal.valueOf(2.50);
                case "Large" -> BigDecimal.valueOf(3.00);
                default -> price;
            };
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return price;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "flavor='" + flavor + '\'' +
                '}';
    }
}
