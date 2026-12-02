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

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
// Methods
   /* public String getSize(String size){
        // choose the size of the Drink: Small, Medium or Large
        try {
            size = "";

            switch (size){
                case "1" -> size = "Small";
                case "2" -> size = "Medium";
                case "3" -> size = "Large";
                default -> System.out.println("Invalid Drink Input");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return size;
    }*/

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;
        // calculate the price of the Drink
        try {
            if (size.equals("Small")){
                price = BigDecimal.valueOf(2.00);
            } else if (size.equals("Medium")) {
                price = BigDecimal.valueOf(2.50);
            } else if (size.equals("Large")) {
                price = BigDecimal.valueOf(3.00);
            }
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
