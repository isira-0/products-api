package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import java.io.InterruptedIOException;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void setPrice() {
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        Product monitor = new PhysicalProduct(1L, "Monitor", 249.99, "60 x 40",5.4 );
        monitor.setPrice(349.99);
        assertEquals(349.99, monitor.getPrice());
    }

    @Test
    void shouldRejectNegativePrice() {
        Product monitor = new PhysicalProduct(1L, "Monitor", 249.99, "60 x 40",5.4 );
        assertThrows(InterruptedIOException.class,()->monitor.setPrice(-249.99));
    }

    @Test
    void shouldUpdatePriceWithDelta() {
        Product monitor = new PhysicalProduct(1L, "Monitor", 249.99, "60 x 40",5.4 );
        monitor.setPrice(349.99);
        assertNotNull(monitor.getPrice());
        assertEquals(349.98,monitor.getPrice(),0.01);
    }
}