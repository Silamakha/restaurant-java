package restaurant.app;

import restaurant.model.Category;
import restaurant.model.Commande;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Menu;
import restaurant.model.Plat;

public class Main_Step3 {

    public static void main(String[] args) {
        Plat starter = new Plat("Salade caprese", 2.0, Category.STARTER);
        starter.addIngredient(new Ingredient("Tomate", 1.5));

        Plat mainCourse = new Plat("Pizza margherita", 5.0, Category.MAIN_COURSE);
        mainCourse.addIngredient(new Ingredient("Mozzarella", 2.5));

        Plat dessert = new Plat("Tiramisu", 3.0, Category.DESSERT);
        dessert.addIngredient(new Ingredient("Mascarpone", 2.0));

        System.out.println("--- Menus ---");
        new Menu(mainCourse).display();
        new Menu(starter, mainCourse, null).display();
        new Menu(null, mainCourse, dessert).display();
        new Menu(starter, mainCourse, dessert).display();

        System.out.println("--- Commande à emporter ---");
        Commande commande = new Commande("Awa Diop", "12 rue des Lilas", "0612345678");
        commande.addLine(new LigneDeCommande(mainCourse, 2));
        commande.addLine(new LigneDeCommande(dessert, 3));
        commande.display();
    }
}