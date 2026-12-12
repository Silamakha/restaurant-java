package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import restaurant.model.Degustation;

class DegustationTest {

    @Test
    void constructorStoresLabelAndPrice() {
        Degustation degustation = new Degustation("Champagne", 35.0);
        assertEquals("Champagne", degustation.getLabel());
        assertEquals(35.0, degustation.getPrice(), 0.001);
    }

    @Test
    void totalPriceIsThePrice() {
        assertEquals(35.0, new Degustation("Champagne", 35.0).getTotalPrice(), 0.001);
    }

    @Test
    void blankLabelThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Degustation(" ", 10.0));
    }

    @Test
    void negativePriceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Degustation("Vin", -5.0));
    }
}