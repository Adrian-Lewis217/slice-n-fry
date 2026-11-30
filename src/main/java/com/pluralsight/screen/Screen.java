package com.pluralsight.screen;

import com.pluralsight.order.Order;

public class Screen {
    private Order order;
    private String[] crusts;
    private String[] meats;
    private String[] cheeses;
    private String[] regularToppings;
    private String[] sauces;
    private String[] drinkFlavors;
    // Constructor

    public Screen(Order order) {
        this.order = order;
        crusts = new String[]{"Thin","Regular","Thick","Cauliflower"};
        meats = new String[]{"Pepperoni","Sausage","Ham","Bacon","Chicken","Meatball"};
        cheeses = new String[]{"Mozzarella","Parmesan","Ricotta","Goat Cheese","Feta"};
        regularToppings = new String[]{"Onions","Mushrooms","Bell Peppers","Olives"
                ,"Tomatoes","Spinach","Basil","Pineapple","Anchovies"};
        sauces = new String[]{"Marinara","Alfredo","Pesto","BBQ","Buffalo","Olive Oil"};
        drinkFlavors = new String[]{"Cola","Lemonade","Iced Tea","Water"};
    }

    public Screen() {
    }

    // Methods

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String[] getCrusts() {
        return crusts;
    }

    public void setCrusts(String[] crusts) {
        this.crusts = crusts;
    }

    public String[] getMeats() {
        return meats;
    }

    public void setMeats(String[] meats) {
        this.meats = meats;
    }

    public String[] getCheeses() {
        return cheeses;
    }

    public void setCheeses(String[] cheeses) {
        this.cheeses = cheeses;
    }

    public String[] getRegularToppings() {
        return regularToppings;
    }

    public void setRegularToppings(String[] regularToppings) {
        this.regularToppings = regularToppings;
    }

    public String[] getSauces() {
        return sauces;
    }

    public void setSauces(String[] sauces) {
        this.sauces = sauces;
    }

    public String[] getDrinkFlavors() {
        return drinkFlavors;
    }

    public void setDrinkFlavors(String[] drinkFlavors) {
        this.drinkFlavors = drinkFlavors;
    }

    public void displayOrder(Order order){}
    public void displayHomeScreen(){}
    public void displayOrderScreen(){}
    public void checkout(){}
}
