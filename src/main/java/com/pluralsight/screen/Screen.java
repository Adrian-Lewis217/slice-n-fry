package com.pluralsight.screen;

import com.pluralsight.custom.*;
import com.pluralsight.order.Order;
import com.pluralsight.order.Product;
import com.pluralsight.product.Drink;
import com.pluralsight.product.GarlicKnot;
import com.pluralsight.product.Pizza;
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

    // Methods
    public void setMeats(String[] meats) {
        this.meats = meats;
    }

    public void setCheeses(String[] cheeses) {
        this.cheeses = cheeses;
    }

    public void setRegularToppings(String[] regularToppings) {
        this.regularToppings = regularToppings;
    }

    public void setSauces(String[] sauces) {
        this.sauces = sauces;
    }

    public void setDrinkFlavors(String[] drinkFlavors) {
        this.drinkFlavors = drinkFlavors;
    }

    public void displayOrder(Order order){
        for (Product product : order.getProducts()) {
            if (product instanceof Pizza pizza) {
                System.out.println("\nPizza");
                System.out.println("--------");
                System.out.println("Size: " + pizza.getSize());
                System.out.println("Crust: " + pizza.getCrust());
                System.out.println("Stuffed Crust: " + (pizza.isStuffedCrust() ? "(Yes)" : "(No)"));
                System.out.println();
                for (Topping topping : pizza.getToppings()) {
                    if (topping instanceof Meat meat) {
                        System.out.println(topping.getName() + (meat.isExtra() ? " (Extra)" : ""));
                        System.out.println("Price: $" + topping.getPrice(pizza.getSize()).setScale(2));
                    } else if (topping instanceof Cheese cheese) {
                        System.out.println(topping.getName() + (cheese.isExtra() ? " (Extra)" : ""));
                        System.out.println("Price: $" + topping.getPrice(pizza.getSize()).setScale(2));
                    } else {
                        System.out.println(topping.getName());
                        System.out.println("Price: $" + topping.getPrice(pizza.getSize()).setScale(2));
                    }
                }
                System.out.println();
                System.out.println("Price: $" + pizza.getPrice(pizza.getSize()).setScale(2));
            }
            if (product instanceof Drink drink) {
                System.out.println("\nDrink");
                System.out.println("--------");
                System.out.println("Size: " + drink.getSize());
                System.out.println("Flavor: " + drink.getFlavor());
                System.out.println("Price: $" + drink.getPrice(drink.getSize()).setScale(2));
                System.out.println();
            }
            if (product instanceof GarlicKnot garlicKnot) {
                System.out.println("\nGarlic Knot");
                System.out.println("--------");
                System.out.println("Price: $" + garlicKnot.getPrice(garlicKnot.getSize()).setScale(2));
                System.out.println();
            }
        }
    }

    public void displayHomeScreen(){
        Scanner input = new Scanner(System.in);

        // while loop for the Home Screen
        boolean running = true;
        while (running) {
            displayHomeLogo();
            System.out.println("-----------");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Enter Option: ");
            String option = input.nextLine().trim();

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

        // while loop for the Order Screen
        boolean running = true;

        while (running) {
            // display orders made so far
            System.out.println("\nYour Order");
            System.out.println("-----------------");
            // Starting Options for Order Screen
            displayOrder(order);
            System.out.println("-----------------");
            System.out.println("\nOrder");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("5) Cancel Order");
            System.out.print("Enter Option: ");
            String option = input.nextLine().trim();

            switch (option) {
                case "1" -> addPizza();
                case "2" -> addDrink();
                case "3" -> addGarlicKnot();
                case "4" -> {
                    checkout();
                    running = false;
                }
                case "5" -> {
                    System.out.println();
                    return;
                }
                case "0" -> running = false;
                default -> {
                    System.out.println("Option don't exist");
                    return;
                }
            }
        }
    }

    public void addPizza(){
        Scanner input = new Scanner(System.in);
        Pizza pizza = new Pizza();
        // while loop for the Add Pizza
        boolean running = true;

        while (running) {
            // Starting Options for addPizza Screen
            System.out.println("\nAdd Pizza");
            System.out.println("1) Crust:");
            System.out.println("2) Pizza Size:");
            System.out.println("3) Meat:");
            System.out.println("4) Cheese:");
            System.out.println("5) Regular Topping:");
            System.out.println("6) Sauce:");
            System.out.println("7) Would you like stuffed crust?");
            System.out.println("8) Add To Order");
            System.out.print("Enter Custom Option: ");
            String option = input.nextLine().trim();

            switch (option) {
                case "1" -> chooseCrust(pizza);
                case "2" -> choosePizzaSize(pizza);
                case "3" -> chooseMeat(pizza);
                case "4" -> chooseCheese(pizza);
                case "5" -> chooseRegularTopping(pizza);
                case "6" -> chooseSauce(pizza);
                case "7" -> isPizzaStuffed(pizza);
                case "8" -> {
                    order.addProduct(pizza);
                    running = false;
                }
                default -> System.out.println("Not On The Menu");
            }
        }
    }

    // Helper Methods for addPizza()
    public void choosePizzaSize(Pizza pizza) {
        Scanner input = new Scanner(System.in);
        // choose the size of the pizza: Personal 8, Medium 12 or Large 16
        String size = "";

        // while loop for the size
        boolean running = true;

        while (running) {
            // Options for Crust
            System.out.println("\nSelect A Size");
            System.out.println("1) Personal 8");
            System.out.println("2) Medium 12");
            System.out.println("3) Large 16");
            System.out.print("Enter Size: ");
            String option = input.nextLine().trim();

            switch (option) {
                case "1" -> {
                    size = "Personal 8";
                    running = false;
                }
                case "2" -> {
                    size = "Medium 12";
                    running = false;
                }
                case "3" -> {
                    size = "Large 16";
                    running = false;
                }
                default -> {
                    System.out.println("Invalid Size Input");
                    return;
                }
            }
            pizza.setSize(size);
        }
    }

    public void chooseCrust(Pizza pizza){
        Scanner input = new Scanner(System.in);

        // prompt the user to choose a crust
        String crust = "";

        // while loop for the crust
        boolean running = true;

        while (running) {
            // Options for Crust
            System.out.println("\nSelect A Crust");
            System.out.println("1) Thin");
            System.out.println("2) Regular");
            System.out.println("3) Thick");
            System.out.println("4) Cauliflower");
            System.out.print("Enter Crust: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    crust = "Thin";
                    pizza.setCrust(crust);
                    running = false;
                }
                case "2" -> {
                    crust = "Regular";
                    pizza.setCrust(crust);
                    running = false;
                }
                case "3" -> {
                    crust = "Thick";
                    pizza.setCrust(crust);
                    running = false;
                }
                case "4" -> {
                    crust = "Cauliflower";
                    pizza.setCrust(crust);
                    running = false;
                }
                default -> {
                    System.out.println("Invalid Crust Input");
                    return;
                }
            }
        }
    }

    public void chooseMeat(Pizza pizza){
        Scanner input = new Scanner(System.in);
        // prompt the user to choose a meat
        String meat = "";
        boolean extra = false;

        // while loop for the meat
        boolean running = true;

        while (running) {
            // Options for Meat
            System.out.println("\nSelect A Meat");
            System.out.println("1) Pepperoni");
            System.out.println("2) Sausage");
            System.out.println("3) Ham");
            System.out.println("4) Bacon");
            System.out.println("5) Chicken");
            System.out.println("6) Meatball");
            System.out.println("7) No Meat");
            System.out.print("Enter Meat Option: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    meat = "Pepperoni";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "2" -> {
                    meat = "Sausage";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "3" -> {
                    meat = "Ham";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "4" -> {
                    meat = "Bacon";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "5" -> {
                    meat = "Chicken";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "6" -> {
                    meat = "Meatball";
                    setMeats(new String[]{meat});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                default -> {
                    System.out.println("Invalid Meat Input");
                    return;
                }
            }
            Meat chooseMeat = new Meat(meat,extra);
            pizza.addTopping(chooseMeat);
        }
    }

    public void chooseCheese(Pizza pizza){
        Scanner input = new Scanner(System.in);
        // prompt the user to choose a cheese
        String cheese = "";
        boolean extra = false;

        // while loop for the Cheese
        boolean running = true;

        while (running) {
            // Options for Cheese
            System.out.println("\nSelect A Cheese");
            System.out.println("1) Mozzarella");
            System.out.println("2) Parmesan");
            System.out.println("3) Ricotta");
            System.out.println("4) Goat Cheese");
            System.out.println("5) Feta");
            System.out.print("Enter Cheese Option: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    cheese = "Mozzarella";
                    setCheeses(new String[]{cheese});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "2" -> {
                    cheese = "Parmesan";
                    setCheeses(new String[]{cheese});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "3" -> {
                    cheese = "Ricotta";
                    setCheeses(new String[]{cheese});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "4" -> {
                    cheese = "Goat Cheese";
                    setCheeses(new String[]{cheese});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                case "5" -> {
                    cheese = "Feta";
                    setCheeses(new String[]{cheese});
                    System.out.print("Do you want extra?(Y/N): ");

                    option = input.nextLine().trim();

                    if (option.equalsIgnoreCase("Y")) {
                        extra = true;
                    } else if (option.equalsIgnoreCase("N")) {
                        extra = false;
                    } else {
                        System.out.println("Invalid Input");
                    }

                    running = false;
                }
                default -> {
                    System.out.println("Invalid Cheese Input");
                    return;
                }
            }
            Cheese chooseCheese = new Cheese(cheese,extra);
            pizza.addTopping(chooseCheese);
        }
    }

    public void chooseRegularTopping(Pizza pizza){

        Scanner input = new Scanner(System.in);
        // prompt the user to choose a regular topping
        String regularTopping = "";
        boolean extra = false;

        // while loop for the regular topping
        boolean running = true;

        while (running) {
            // Options for regular topping
            System.out.println("\nSelect a Regular Topping");
            System.out.println("1) Onions");
            System.out.println("2) Mushrooms");
            System.out.println("3) Bell Peppers");
            System.out.println("4) Olives");
            System.out.println("5) Tomatoes");
            System.out.println("6) Spinach");
            System.out.println("7) Basil");
            System.out.println("8) Pineapple");
            System.out.println("9) Anchovies");
            System.out.print("Enter Topping Option: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    regularTopping = "Onions";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "2" -> {
                    regularTopping = "Mushrooms";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "3" -> {
                    regularTopping = "Bell Peppers";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "4" -> {
                    regularTopping = "Olives";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "5" -> {
                    regularTopping = "Tomatoes";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "6" -> {
                    regularTopping = "Spinach";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "7" -> {
                    regularTopping = "Basil";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "8" -> {
                    regularTopping = "Pineapple";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                case "9" -> {
                    regularTopping = "Anchovies";
                    setRegularToppings(new String[]{regularTopping});
                    running = false;
                }
                default -> {
                    System.out.println("Invalid Topping Input");
                    return;
                }
            }
            RegularTopping chooseRegularTopping = new RegularTopping(regularTopping);
            pizza.addTopping(chooseRegularTopping);
        }
    }

    public void chooseSauce(Pizza pizza){
        Scanner input = new Scanner(System.in);
        // prompt the user to choose a sauce
        String sauce = "";

        // while loop for the sauce
        boolean running = true;

        while (running) {
            // Options for sauce
            System.out.println("\nSelect A Sauce");
            System.out.println("1) Marinara");
            System.out.println("2) Alfredo");
            System.out.println("3) Pesto");
            System.out.println("4) BBQ");
            System.out.println("5) Buffalo");
            System.out.println("6) Olive Oil");
            System.out.print("Enter Sauce Option: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    sauce = "Marinara";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                case "2" -> {
                    sauce = "Alfredo";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                case "3" -> {
                    sauce = "Pesto";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                case "4" -> {
                    sauce = "BBQ";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                case "5" -> {
                    sauce = "Buffalo";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                case "6" -> {
                    sauce = "Olive Oil";
                    setSauces(new String[]{sauce});
                    running = false;
                }
                default -> {
                    System.out.println("Invalid Sauce Input");
                    return;
                }
            }
            Sauce chooseSauce = new Sauce(sauce);
            pizza.addTopping(chooseSauce);
        }
    }

    public void isPizzaStuffed(Pizza pizza){
        Scanner input = new Scanner(System.in);
        // Prompt if pizza's crust is stuffed
        boolean stuffedCrust = false;

        System.out.print("\nWould you like to add stuffed crust?(Y/N): ");

        // if statement for input
        String option = input.nextLine().trim();

        if (option.equalsIgnoreCase("Y")) {
            stuffedCrust = true;
        } else if (option.equalsIgnoreCase("N")) {
            stuffedCrust = false;
        } else {
            System.out.println("Invalid Input");
            return;
        }
        pizza.setStuffedCrust(stuffedCrust);
    }

    public void addDrink(){
        chooseDrinkFlavor();
    }

    // Helper Methods for addDrink()
    public void chooseDrinkFlavor(){
        Scanner input = new Scanner(System.in);
        // prompt the user to choose a drink flavor
        String drinkFlavor = "";
        String drinkSize = "";

        // while loop for the drink
        boolean running = true;

        while (running) {
            // Options for flavors
            System.out.println("Select A Drink Flavor");
            System.out.println("1) Cola");
            System.out.println("2) Lemonade");
            System.out.println("3) Iced Tea");
            System.out.println("4) Water");
            System.out.print("Enter Option: ");
            String option = input.nextLine().trim();

            switch (option){
                case "1" -> {
                    drinkFlavor = "Cola";
                    setDrinkFlavors(new String[]{drinkFlavor});
                    System.out.println("\nPick A Cup Size");
                    System.out.println("1) Small");
                    System.out.println("2) Medium");
                    System.out.println("3) Large");
                    System.out.print("Enter Size Option: ");
                    option = input.nextLine().trim();
                    switch (option) {
                        case "1" -> drinkSize = "Small";
                        case "2" -> drinkSize = "Medium";
                        case "3" -> drinkSize = "Large";
                        default -> {
                            System.out.println("Invalid Input");
                            return;
                        }
                    }
                    running = false;
                }
                case "2" -> {
                    drinkFlavor = "Lemonade";
                    setDrinkFlavors(new String[]{drinkFlavor});
                    System.out.println("\nPick A Cup Size");
                    System.out.println("1) Small");
                    System.out.println("2) Medium");
                    System.out.println("3) Large");
                    System.out.print("Enter Size Option: ");
                    option = input.nextLine().trim();
                    switch (option) {
                        case "1" -> drinkSize = "Small";
                        case "2" -> drinkSize = "Medium";
                        case "3" -> drinkSize = "Large";
                        default -> {
                            System.out.println("Invalid Input");
                            return;
                        }
                    }
                    running = false;
                }
                case "3" -> {
                    drinkFlavor = "Iced Tea";
                    setDrinkFlavors(new String[]{drinkFlavor});
                    System.out.println("\nPick A Cup Size");
                    System.out.println("1) Small");
                    System.out.println("2) Medium");
                    System.out.println("3) Large");
                    System.out.print("Enter Size Option: ");
                    option = input.nextLine().trim();
                    switch (option) {
                        case "1" -> drinkSize = "Small";
                        case "2" -> drinkSize = "Medium";
                        case "3" -> drinkSize = "Large";
                        default -> {
                            System.out.println("Invalid Input");
                            return;
                        }
                    }
                    running = false;
                }
                case "4" -> {
                    drinkFlavor = "Water";
                    setDrinkFlavors(new String[]{drinkFlavor});
                    System.out.println("\nPick A Cup Size");
                    System.out.println("1) Small");
                    System.out.println("2) Medium");
                    System.out.println("3) Large");
                    System.out.print("Enter Size Option: ");
                    option = input.nextLine().trim();
                    switch (option) {
                        case "1" -> drinkSize = "Small";
                        case "2" -> drinkSize = "Medium";
                        case "3" -> drinkSize = "Large";
                        default -> {
                            System.out.println("Invalid Input");
                            return;
                        }
                    }
                    running = false;
                }

                default -> {
                    System.out.println("Invalid Drink Input");
                    return;
                }
            }
            Drink chooseDrinkFlavor = new Drink(drinkSize,drinkFlavor);
            order.addProduct(chooseDrinkFlavor);
        }
    }

    public void addGarlicKnot(){
        order.addProduct(new GarlicKnot());
    }

    public void checkout(){
        System.out.println("\n----- ORDER SUMMARY -----");

        // if order is empty prompt and return
        if (order.isEmpty()) {
            System.out.println(" Please choose a item");
            return;
        }

        // display order then total
        displayOrder(order);
        System.out.println("------------");

        // display the total of order
        System.out.println("------------");
        System.out.println("\nTotal: $" + order.getTotal().setScale(2));
        System.out.println("------------");

        // create a receipt and add to folder
        Receipt receipt = new Receipt();
        System.out.println("\nCreating the file");
        receipt.createFile(order);
        System.out.println();
    }

    public void displayHomeLogo() {
        System.out.println("""
                ========================================================================
                
                 ███████╗██╗     ██╗ ██████╗███████╗
                 ██╔════╝██║     ██║██╔════╝██╔════╝
                 ███████╗██║     ██║██║     █████╗
                 ╚════██║██║     ██║██║     ██╔══╝
                 ███████║███████╗██║╚██████╗███████╗
                 ╚══════╝╚══════╝╚═╝ ╚═════╝╚══════╝
                
                  ███╗   ██╗      ███████╗██████╗ ██╗   ██╗
                  ████╗  ██║      ██╔════╝██╔══██╗╚██╗ ██╔╝
                  ██╔██╗ ██║█████╗█████╗  ██████╔╝ ╚████╔╝
                  ██║╚██╗██║╚════╝██╔══╝  ██╔══██╗  ╚██╔╝
                  ██║ ╚████║      ██║     ██║  ██║   ██║
                  ╚═╝  ╚═══╝      ╚═╝     ╚═╝  ╚═╝   ╚═╝
                
                                         HOME
                
                ========================================================================
                """);
    }

}
