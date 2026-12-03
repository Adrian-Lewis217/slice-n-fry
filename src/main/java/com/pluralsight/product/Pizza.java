package com.pluralsight.product;

import com.pluralsight.custom.Topping;
import com.pluralsight.order.Product;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza extends Product {
    private String crust;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    // Constructor
    public Pizza() {
        this.toppings = new ArrayList<>();
    }

    // Methods
    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;

        // calculate the price of the pizza size
        try {
            price = switch (size) {
                case "Personal 8" -> BigDecimal.valueOf(8.50);
                case "Medium 12" -> BigDecimal.valueOf(12.00);
                case "Large 16" -> BigDecimal.valueOf(16.50);
                default -> price;
            };
            // add toppings to price
            for (Topping topping : toppings) {
                price = price.add(new BigDecimal(String.valueOf(topping.getPrice(size))));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return price;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "crust='" + crust + '\'' +
                ", stuffedCrust=" + stuffedCrust +
                ", toppings=" + toppings +
                '}';
    }
}
