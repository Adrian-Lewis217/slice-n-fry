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

    public Pizza(String size, String crust, boolean stuffedCrust) {
        super(size);
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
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

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public String getSize(String size){
        // choose the size of the pizza: Personal 8, Medium 12 or Large 16
        try {
            size = "";
            
            switch (size){
                case "1" -> size = "Personal 8";
                case "2" -> size = "Medium 12";
                case "3" -> size = "Large 16";
                default -> System.out.println("Invalid Pizza Input");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return size;
    }

    @Override
    public BigDecimal getPrice(Product product) {
        BigDecimal price = BigDecimal.ZERO;
        // calculate the price of the pizza
        try {
            if (product.equals("Personal 8")){
                price = BigDecimal.valueOf(8.50);
            } else if (product.equals("Medium 12")) {
                price = BigDecimal.valueOf(12.00);
            } else if (product.equals("Large 16")) {
                price = BigDecimal.valueOf(16.50);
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
