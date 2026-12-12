package restaurant.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import restaurant.model.Category;
import restaurant.model.Ingredient;
import restaurant.model.Menu;
import restaurant.model.Plat;

class MenuTest {

    private Plat starter;
    private Plat mainCourse;
    private Plat dessert;
    private Menu menu;

    @BeforeEach
    void setUp() {
        starter = new Plat("Salade", 2.0, Category.STARTER);
        starter.addIngredient(new Ingredient("Tomate", 1.5));
        mainCourse = new Plat("Pizza", 5.0, Category.MAIN_COURSE);
        mainCourse.addIngredient(new Ingredient("Mozzarella", 2.5));
        dessert = new Plat("Tiramisu", 3.0, Category.DESSERT);
        menu = new Menu(starter, mainCourse, dessert);
    }

    @Test
    void constructorStoresDishes() {
        assertEquals(starter, menu.getStarter());
        assertEquals(mainCourse, menu.getMainCourse());
        assertEquals(dessert, menu.getDessert());
    }

    @Test
    void totalPriceIsSumOfDishPrices() {
        assertEquals(14.0, menu.getTotalPrice(), 0.001);
    }

    @Test
    void totalPriceFollowsDishChanges() {
        starter.addIngredient(new Ingredient("Basilic", 0.5));
        assertEquals(14.5, menu.getTotalPrice(), 0.001);
    }

    @Test
    void constructorWithWrongCategoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Menu(mainCourse, mainCourse, dessert));
    }

    @Test
    void constructorWithNullDishThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Menu(starter, null, dessert));
    }

    @Test
    void setDessertWithWrongCategoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> menu.setDessert(starter));
    }
    
    @Test
    void mainCourseOnlyMenuHasNoStarterNorDessert() {
        Menu mainOnly = new Menu(mainCourse);
        assertNull(mainOnly.getStarter());
        assertNull(mainOnly.getDessert());
        assertFalse(mainOnly.hasStarter());
        assertFalse(mainOnly.hasDessert());
        assertEquals(7.5, mainOnly.getTotalPrice(), 0.001);
    }

    @Test
    void starterAndMainCourseMenuTotal() {
        Menu menuWithoutDessert = new Menu(starter, mainCourse, null);
        assertTrue(menuWithoutDessert.hasStarter());
        assertFalse(menuWithoutDessert.hasDessert());
        assertEquals(11.0, menuWithoutDessert.getTotalPrice(), 0.001);
    }

    @Test
    void mainCourseAndDessertMenuTotal() {
        Menu menuWithoutStarter = new Menu(null, mainCourse, dessert);
        assertFalse(menuWithoutStarter.hasStarter());
        assertTrue(menuWithoutStarter.hasDessert());
        assertEquals(10.5, menuWithoutStarter.getTotalPrice(), 0.001);
    }

    @Test
    void setStarterToNullRemovesStarter() {
        menu.setStarter(null);
        assertFalse(menu.hasStarter());
        assertEquals(10.5, menu.getTotalPrice(), 0.001);
    }

    @Test
    void optionalDishWithWrongCategoryStillThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Menu(dessert, mainCourse, null));
    }
}