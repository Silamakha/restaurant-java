package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import restaurant.model.Category;
import restaurant.model.Commande;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Plat;

class CommandeTest {

    private Commande commande;
    private LigneDeCommande pizzaLine;
    private LigneDeCommande tiramisuLine;

    @BeforeEach
    void setUp() {
        Plat pizza = new Plat("Pizza", 5.0, Category.MAIN_COURSE);
        pizza.addIngredient(new Ingredient("Mozzarella", 2.5));
        Plat tiramisu = new Plat("Tiramisu", 3.0, Category.DESSERT);
        pizzaLine = new LigneDeCommande(pizza, 2);
        tiramisuLine = new LigneDeCommande(tiramisu, 1);
        commande = new Commande("Awa Diop", "12 rue des Lilas", "0612345678");
    }

    @Test
    void emptyOrderHasNoLinesAndZeroPrice() {
        assertTrue(commande.getLines().isEmpty());
        assertEquals(0.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void addLineIncreasesSize() {
        commande.addLine(pizzaLine);
        assertEquals(1, commande.getLines().size());
    }

    @Test
    void constructorWithLinesStoresThem() {
        Commande withLines = new Commande("Awa Diop", "12 rue des Lilas", "0612345678", List.of(pizzaLine, tiramisuLine));
        assertEquals(2, withLines.getLines().size());
    }

    @Test
    void totalPriceIsSumOfLinePrices() {
        commande.addLine(pizzaLine);
        commande.addLine(tiramisuLine);
        assertEquals(18.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void removeExistingLineReturnsTrueAndUpdatesPrice() {
        commande.addLine(pizzaLine);
        commande.addLine(tiramisuLine);
        assertTrue(commande.removeLine(tiramisuLine));
        assertEquals(15.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void removeMissingLineReturnsFalse() {
        assertFalse(commande.removeLine(pizzaLine));
    }

    @Test
    void addNullLineThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> commande.addLine(null));
    }

    @Test
    void getLinesIsNotModifiableFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> commande.getLines().add(pizzaLine));
    }
    
    @Test
    void constructorStoresCustomerInformation() {
        assertEquals("Awa Diop", commande.getCustomerName());
        assertEquals("12 rue des Lilas", commande.getAddress());
        assertEquals("0612345678", commande.getPhoneNumber());
    }

    @Test
    void blankCustomerNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Commande(" ", "12 rue des Lilas", "0612345678"));
    }

    @Test
    void nullAddressThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Commande("Awa Diop", null, "0612345678"));
    }

    @Test
    void blankPhoneNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Commande("Awa Diop", "12 rue des Lilas", ""));
    }

    @Test
    void noFreeLineWithTwoLines() {
        commande.addLine(pizzaLine);
        commande.addLine(tiramisuLine);
        assertEquals(18.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void cheapestLineIsFreeFromThreeLines() {
        commande.addLine(pizzaLine);
        commande.addLine(tiramisuLine);
        commande.addLine(new LigneDeCommande(new Plat("Salade", 4.0, Category.STARTER), 1));
        assertEquals(19.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void onlyOneLineIsFreeWithFourLines() {
        commande.addLine(pizzaLine);
        commande.addLine(tiramisuLine);
        commande.addLine(new LigneDeCommande(new Plat("Salade", 4.0, Category.STARTER), 1));
        commande.addLine(new LigneDeCommande(new Plat("Soupe", 6.0, Category.STARTER), 1));
        assertEquals(25.0, commande.getTotalPrice(), 0.001);
    }

    @Test
    void freeLineIsComparedOnLinePriceNotDishPrice() {
        commande.addLine(new LigneDeCommande(new Plat("Cafe", 1.0, Category.DESSERT), 10));
        commande.addLine(new LigneDeCommande(new Plat("Thé", 3.0, Category.DESSERT), 1));
        commande.addLine(new LigneDeCommande(new Plat("Eau", 2.0, Category.DESSERT), 2));
        assertEquals(14.0, commande.getTotalPrice(), 0.001);
    }
  
}