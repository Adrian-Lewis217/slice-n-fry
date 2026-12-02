package com.pluralsight.screen;

import com.pluralsight.order.Order;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;

public class Receipt {
    private final LocalDateTime fileName = LocalDateTime.now();

    // Constructor

    public Receipt() {
    }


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
    public void printReceipt(){
        try (BufferedReader br = new BufferedReader(new FileReader(String.valueOf(fileName)))) {
            String line;

            // first line should be the date and time
            int lineNumber = 0;

            // while loop for reading the receipt
            while ((line = br.readLine()) != null){
                String[] sections = line.split("");
                if (lineNumber == 0) {
                    String receiptName;
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Receipt{" +
                "fileName=" + fileName +
                '}';
    }
}
