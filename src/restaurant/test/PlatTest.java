package restaurant.test;


import restaurant.model.Ingredient;
import restaurant.model.Category;
import restaurant.model.Plat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlatTest {

    private Plat plat;
    private Ingredient tomato;
    private Ingredient mozzarella;

    @BeforeEach
    void setUp() {
        plat = new Plat("Salade caprese", 5.0, Category.STARTER);
        tomato = new Ingredient("Tomate", 1.5);
        mozzarella = new Ingredient("Mozzarella", 2.5);
    }

    @Test
    void constructorStoresAllFields() {
        assertEquals("Salade caprese", plat.getTitle());
        assertEquals(5.0, plat.getFlatFee(), 0.001);
        assertEquals(Category.STARTER, plat.getCategory());
        assertTrue(plat.getIngredients().isEmpty());
    }

    @Test
    void constructorWithIngredientsCopiesThem() {
        Plat withIngredients = new Plat("Pizza", 11.0, Category.MAIN_COURSE, List.of(tomato, mozzarella));
        assertEquals(2, withIngredients.getIngredients().size());
    }

    @Test
    void addIngredientIncreasesSize() {
        plat.addIngredient(tomato);
        assertEquals(1, plat.getIngredients().size());
        assertTrue(plat.getIngredients().contains(tomato));
    }

    @Test
    void addNullIngredientThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> plat.addIngredient(null));
    }

    @Test
    void removeExistingIngredientReturnsTrue() {
        plat.addIngredient(tomato);
        assertTrue(plat.removeIngredient(new Ingredient("Tomate", 1.5)));
        assertTrue(plat.getIngredients().isEmpty());
    }

    @Test
    void removeMissingIngredientReturnsFalse() {
        assertFalse(plat.removeIngredient(tomato));
    }

    @Test
    void getIngredientsIsNotModifiableFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> plat.getIngredients().add(tomato));
    }

    @Test
    void negativeFlatFeeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Plat("Soupe", -1, Category.STARTER));
    }

    @Test
    void nullCategoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Plat("Soupe", 5, null));
    }

    @Test
    void blankTitleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Plat(" ", 5, Category.STARTER));
    }
    
    @Test
    void priceWithoutIngredientsEqualsFlatFee() {
        assertEquals(5.0, plat.getPrice(), 0.001);
    }

    @Test
    void priceIsSumOfUnitPricesPlusFlatFee() {
        plat.addIngredient(tomato);
        plat.addIngredient(mozzarella);
        assertEquals(9.0, plat.getPrice(), 0.001);
    }

    @Test
    void priceDecreasesAfterRemovingIngredient() {
        plat.addIngredient(tomato);
        plat.addIngredient(mozzarella);
        plat.removeIngredient(mozzarella);
        assertEquals(6.5, plat.getPrice(), 0.001);
    }
    
}