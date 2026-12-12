package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import restaurant.model.Category;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Plat;

class LigneDeCommandeTest {

    private Plat pizza;

    @BeforeEach
    void setUp() {
        pizza = new Plat("Pizza", 5.0, Category.MAIN_COURSE);
        pizza.addIngredient(new Ingredient("Mozzarella", 2.5));
    }

    @Test
    void constructorStoresPlatAndQuantity() {
        LigneDeCommande line = new LigneDeCommande(pizza, 2);
        assertEquals(pizza, line.getPlat());
        assertEquals(2, line.getQuantity());
    }

    @Test
    void priceIsDishPriceTimesQuantity() {
        assertEquals(15.0, new LigneDeCommande(pizza, 2).getPrice(), 0.001);
    }

    @Test
    void priceFollowsDishChanges() {
        LigneDeCommande line = new LigneDeCommande(pizza, 2);
        pizza.addIngredient(new Ingredient("Basilic", 0.5));
        assertEquals(16.0, line.getPrice(), 0.001);
    }

    @Test
    void zeroQuantityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new LigneDeCommande(pizza, 0));
    }

    @Test
    void negativeQuantityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new LigneDeCommande(pizza, -1));
    }

    @Test
    void nullDishThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new LigneDeCommande(null, 1));
    }
}