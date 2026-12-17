
package com.ecommerce;

public class ProductService {

    public String getProductName() {
        return "Laptop";
    }

    public double getProductPrice() {
        return 55000.0;
    }

    public boolean isAvailable() {
        return true;
    }

    public double calculateDiscount(double price, double discountPercentage) {
        return price - (price * discountPercentage / 100);
    }
}
