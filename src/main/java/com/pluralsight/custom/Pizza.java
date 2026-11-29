package com.pluralsight.custom;

import java.util.ArrayList;
import java.util.List;

public class Pizza {
    private String crust;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    // Constructor
    public Pizza(String crust, boolean stuffedCrust) {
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

    public String getSize(){
        return null;
    }

    public String getPrice(){
        return null;
    }
}
