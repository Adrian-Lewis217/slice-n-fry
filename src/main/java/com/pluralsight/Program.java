package com.pluralsight;

import com.pluralsight.order.Order;
import com.pluralsight.screen.Screen;

public class Program {
    public static void main(String[] args) {
        // Home Screen
        Order order = new Order();
        Screen screen = new Screen(order);
        screen.displayHomeScreen();

        // Order Screen
        // Custom Screen
        // Checkout Screen

    }
}
