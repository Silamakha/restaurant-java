package restaurant.app;

import restaurant.model.Category;
import restaurant.model.Ingredient;
import restaurant.model.Menu;
import restaurant.model.Plat;

public class Main_Step2 {

    public static void main(String[] args) {
        Plat starter = new Plat("Salade caprese", 2.0, Category.STARTER);
        starter.addIngredient(new Ingredient("Tomate", 1.5));
        starter.addIngredient(new Ingredient("Mozzarella", 2.5));

        Plat mainCourse = new Plat("Pizza margherita", 5.0, Category.MAIN_COURSE);
        mainCourse.addIngredient(new Ingredient("Pâte", 1.0));
        mainCourse.addIngredient(new Ingredient("Tomate", 1.5));

        Plat dessert = new Plat("Tiramisu", 3.0, Category.DESSERT);
        dessert.addIngredient(new Ingredient("Mascarpone", 2.0));

        Menu menu = new Menu(starter, mainCourse, dessert);
        menu.display();

        starter.removeIngredient(new Ingredient("Mozzarella", 2.5));
        System.out.println("Après retrait de la mozzarella :");
        menu.display();
    }
}