package com.pluralsight.screen;

import com.pluralsight.custom.Cheese;
import com.pluralsight.custom.Meat;
import com.pluralsight.custom.Topping;
import com.pluralsight.order.Order;
import com.pluralsight.order.Product;
import com.pluralsight.product.Drink;
import com.pluralsight.product.GarlicKnot;
import com.pluralsight.product.Pizza;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private final LocalDateTime fileName = LocalDateTime.now();

    // Constructor
    public Receipt() {
    }

    // Methods
    public void createFile(Order order){
        // change the format so the date and time can be used as a name
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");
        String formattedFileName = fileName.format(dateTimeFormatter);

        // add a path to a folder
        String filePath = "receipts/" + formattedFileName + ".txt";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter((filePath)));

            // display the receipt
            String receiptText = createReceipt(order);

            // write the text to the file
            bw.write(receiptText);

            bw.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public String createReceipt(Order order){
        // use StringBuilder to save order to a file
        StringBuilder receipt = new StringBuilder();

        for (Product product : order.getProducts()) {
            if (product instanceof Pizza pizza) {
                receipt.append("Pizza\n");
                receipt.append("--------\n");
                receipt.append("Size: ").append(pizza.getSize()).append("\n");
                receipt.append("Crust: ").append(pizza.getCrust()).append("\n");
                receipt.append("Stuffed Crust: ").append(pizza.isStuffedCrust() ? "(Yes)" : "(No)").append("\n");
                for (Topping topping : pizza.getToppings()) {
                    if (topping instanceof Meat meat) {
                        receipt.append(topping.getName()).append(meat.isExtra() ? " (Extra)" : "").append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    } else if (topping instanceof Cheese cheese) {
                        receipt.append(topping.getName()).append(cheese.isExtra() ? " (Extra)" : "").append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    } else {
                        receipt.append(topping.getName()).append("\n");
                        receipt.append("Price: $").append(topping.getPrice(pizza.getSize()).setScale(2)).append("\n");
                    }
                }
                receipt.append("Price: $").append(pizza.getPrice(pizza.getSize()).setScale(2)).append("\n");
            }
            if (product instanceof Drink drink) {
                receipt.append("Drink\n");
                receipt.append("--------\n");
                receipt.append("Size: ").append(drink.getSize()).append("\n");
                receipt.append("Flavor: ").append(drink.getFlavor()).append("\n");
                receipt.append("Price: $").append(drink.getPrice(drink.getSize()).setScale(2)).append("\n");
            }
            if (product instanceof GarlicKnot garlicKnot) {
                receipt.append("Garlic Knot\n");
                receipt.append("--------\n");
                receipt.append("Price: $").append(garlicKnot.getPrice(garlicKnot.getSize()).setScale(2)).append("\n");
            }
        }
        receipt.append("\nTotal: $").append(order.getTotal().setScale(2)).append("\n");

        return receipt.toString();
    }

    @Override
    public String toString() {
        return "Receipt{" +
                "fileName=" + fileName +
                '}';
    }
}
