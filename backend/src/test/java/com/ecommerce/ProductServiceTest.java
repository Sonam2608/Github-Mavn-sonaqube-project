
package com.ecommerce;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private final ProductService service = new ProductService();

    @Test
    void testProductName() {
        assertEquals("Laptop", service.getProductName());
    }

    @Test
    void testProductPrice() {
        assertEquals(55000.0, service.getProductPrice());
    }

    @Test
    void testProductAvailability() {
        assertTrue(service.isAvailable());
    }

    @Test
    void testDiscountCalculation() {
        assertEquals(45000.0,
                service.calculateDiscount(50000, 10));
    }
}
