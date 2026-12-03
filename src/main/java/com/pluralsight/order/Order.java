package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products;

    // Constructor
    public Order() {
        this.products = new ArrayList<>();
    }

    // Methods
    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product){
        // add a product to the list of products
        products.add(product);
    }

    public BigDecimal getTotal(){
        BigDecimal totalCost = BigDecimal.ZERO;

        // get the price for each product in the list
        for (Product product : products) {
            BigDecimal totalPrice = product.getPrice(product.getSize());
            totalCost = totalCost.add(totalPrice);
        }

        return totalCost;
    }

    public boolean isEmpty(){
        return products.isEmpty();
    }

    @Override
    public String toString() {
        return "Order{" +
                "products=" + products +
                '}';
    }
}
