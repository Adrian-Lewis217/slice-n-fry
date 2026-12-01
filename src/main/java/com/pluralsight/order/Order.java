package com.pluralsight.order;

import com.pluralsight.custom.Meat;
import com.pluralsight.custom.Topping;
import com.pluralsight.product.Pizza;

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

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product){
        // add a product to the list of products
        List<Product> products = new ArrayList<>();
        products.add(product);
    }

    public BigDecimal getTotal(String size){
        BigDecimal totalCost = BigDecimal.ZERO;

        // get the price for each product in the list
        for (Product product : products) {
            BigDecimal totalPrice = product.getPrice(size);
            totalCost = totalCost.add(new BigDecimal(String.valueOf(totalPrice)));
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
