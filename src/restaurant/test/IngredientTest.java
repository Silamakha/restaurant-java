package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import restaurant.model.Ingredient;

class IngredientTest {

    @Test
    void constructorStoresLabelAndUnitPrice() {
        Ingredient ingredient = new Ingredient("Tomate", 1.5);
        assertEquals("Tomate", ingredient.getLabel());
        assertEquals(1.5, ingredient.getUnitPrice(), 0.001);
    }

    @Test
    void constructorWithBlankLabelThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(" ", 1.0));
    }

    @Test
    void constructorWithNullLabelThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(null, 1.0));
    }

    @Test
    void negativeUnitPriceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient("Sel", -1));
    }

    @Test
    void ingredientsWithSameLabelAndPriceAreEqual() {
        assertEquals(new Ingredient("Sel", 0.5), new Ingredient("Sel", 0.5));
        assertEquals(new Ingredient("Sel", 0.5).hashCode(), new Ingredient("Sel", 0.5).hashCode());
    }

    @Test
    void ingredientsWithDifferentLabelsAreNotEqual() {
        assertNotEquals(new Ingredient("Sel", 0.5), new Ingredient("Poivre", 0.5));
    }

    @Test
    void ingredientsWithDifferentPricesAreNotEqual() {
        assertNotEquals(new Ingredient("Sel", 0.5), new Ingredient("Sel", 0.8));
    }

    @Test
    void toStringContainsLabelAndPrice() {
        assertEquals("Sel (0.5 EUR)", new Ingredient("Sel", 0.5).toString());
    }
}