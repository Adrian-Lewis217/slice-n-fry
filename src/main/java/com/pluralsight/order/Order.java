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
    public void addProduct(Product product){}

    public BigDecimal getTotal(){
        return null;
    }

    public boolean isEmpty(){
        return;
    }

}
