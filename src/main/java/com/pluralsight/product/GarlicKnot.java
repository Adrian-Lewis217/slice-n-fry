package com.pluralsight.product;

import com.pluralsight.order.Product;

import java.math.BigDecimal;

public class GarlicKnot extends Product {
    // Constructor

    public GarlicKnot(String size) {
        super(size);
    }

    public GarlicKnot() {
    }
    // Methods

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.valueOf(1.50);
        return price;
    }
}
