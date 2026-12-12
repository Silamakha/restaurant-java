package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import restaurant.model.Category;
import restaurant.model.Commande;
import restaurant.model.IBillable;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Menu;
import restaurant.model.Plat;
import restaurant.model.Recette;
import restaurant.model.Degustation;


class RecetteTest {

    private Recette recette;
    private Menu menu;
    private Commande commande;
    private Degustation degustation;

    @BeforeEach
    void setUp() {
        Plat pizza = new Plat("Pizza", 5.0, Category.MAIN_COURSE);
        pizza.addIngredient(new Ingredient("Mozzarella", 2.5));
        menu = new Menu(pizza);
        commande = new Commande("Awa Diop", "12 rue des Lilas", "0612345678");
        commande.addLine(new LigneDeCommande(pizza, 2));
        recette = new Recette();
        degustation = new Degustation("Champagne", 35.0);
    }

    @Test
    void emptyRevenueIsZero() {
        assertTrue(recette.getBilledItems().isEmpty());
        assertEquals(0.0, recette.getTotalRevenue(), 0.001);
    }

    @Test
    void revenueIsSumOfMenusAndOrders() {
        recette.addBilledItem(menu);
        recette.addBilledItem(commande);
        assertEquals(22.5, recette.getTotalRevenue(), 0.001);
    }

    @Test
    void revenueAcceptsNewBillableTypesWithoutChangingRecette() {
        IBillable cookingClass = () -> 40.0;
        recette.addBilledItem(menu);
        recette.addBilledItem(cookingClass);
        assertEquals(47.5, recette.getTotalRevenue(), 0.001);
    }

    @Test
    void removeBilledItemUpdatesRevenue() {
        recette.addBilledItem(menu);
        recette.addBilledItem(commande);
        assertTrue(recette.removeBilledItem(commande));
        assertEquals(7.5, recette.getTotalRevenue(), 0.001);
    }

    @Test
    void removeMissingItemReturnsFalse() {
        assertFalse(recette.removeBilledItem(menu));
    }

    @Test
    void addNullItemThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> recette.addBilledItem(null));
    }

    @Test
    void getBilledItemsIsNotModifiableFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> recette.getBilledItems().add(menu));
    }
    
    @Test
    void revenueIncludesDegustation() {
        recette.addBilledItem(menu);
        recette.addBilledItem(degustation);
        assertEquals(42.5, recette.getTotalRevenue(), 0.001);
    }

    @Test
    void revenueMixesMenusOrdersAndDegustations() {
        recette.addBilledItem(menu);
        recette.addBilledItem(commande);
        recette.addBilledItem(degustation);
        assertEquals(57.5, recette.getTotalRevenue(), 0.001);
    }
}