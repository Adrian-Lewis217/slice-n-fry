package com.pluralsight.screen;

import com.pluralsight.order.Order;
import com.pluralsight.order.Product;

import java.util.Scanner;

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

    public void displayOrder(Order order){
        order.getProducts();
    }
    public void displayHomeScreen(){
        Scanner input = new Scanner(System.in);

        // while loop for the Home Screen
        boolean running = true;
        while (running) {
            System.out.println("Home");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            String option = input.nextLine();
            // If 1 begin the order, else exit
            switch (option) {
                case "1" -> displayOrderScreen();
                case "0" -> running = false;
                default -> {
                    System.out.println("Invalid Option");
                    return;
                }
            }
        }
    }
    public void displayOrderScreen(){
        Scanner input = new Scanner(System.in);
        // display orders made so far
        displayOrder(order);

        // while loop for the Order Screen
        boolean running = true;

        while (running) {
            // Starting Options for Order Screen
            System.out.println("Order");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("5) Cancel Order");
            String option = input.nextLine();

            switch (option) {
                case "1" -> addPizza();
                case "2" -> addDrink();
                case "3" -> addGarlicKnot();
                case "4" -> checkout();
                case "0" -> running = false;
                default -> {
                    System.out.println("Not On The Menu");
                    return;
                }
            }
        }
    }
    public void addPizza(){}
    public void addDrink(){}
    public void addGarlicKnot(){}
    public void checkout(){}
}
