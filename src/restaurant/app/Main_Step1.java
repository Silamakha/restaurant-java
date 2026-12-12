package restaurant.app;

import restaurant.model.Category;
import restaurant.model.Ingredient;
import restaurant.model.Plat;

public class Main_Step1 {

    public static void main(String[] args) {
        Ingredient tomato = new Ingredient("Tomate", 1.5);
        Ingredient mozzarella = new Ingredient("Mozzarella", 2);
        Ingredient papricca = new Ingredient("Papricca", 3);

        tomato.display();

        Plat salad = new Plat("Salade caprese", 8.5, Category.STARTER);
        salad.addIngredient(tomato);
        salad.addIngredient(mozzarella);
        salad.addIngredient(papricca);
        salad.display();

        salad.removeIngredient(papricca);
        System.out.println("Après suppression du papricca :");
        salad.display();

        Plat dessert = new Plat("Tiramisu", 6.0, Category.DESSERT);
        dessert.display();
    }
}