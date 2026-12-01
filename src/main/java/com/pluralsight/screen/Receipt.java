package com.pluralsight.screen;

import com.pluralsight.order.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;

public class Receipt {
    private final LocalDateTime fileName = LocalDateTime.now();

    // Constructor

    // Methods


    public void createFile(Order order){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(String.valueOf(fileName)))){
            // Header is the date and time of the order
            bw.write(String.valueOf(fileName));
            // Write the order's receipt
            bw.write(String.valueOf(order));

            // add file to a folder

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void printReceipt(){}
}
