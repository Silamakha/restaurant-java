package restaurant.app;

import restaurant.model.Category;
import restaurant.model.Commande;
import restaurant.model.Degustation;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Menu;
import restaurant.model.Plat;
import restaurant.model.Recette;

public class Main_Step5 {

    public static void main(String[] args) {
        Plat starter = new Plat("Salade caprese", 2.0, Category.STARTER);
        starter.addIngredient(new Ingredient("Tomate", 1.5));
        Plat mainCourse = new Plat("Pizza margherita", 5.0, Category.MAIN_COURSE);
        mainCourse.addIngredient(new Ingredient("Mozzarella", 2.5));
        Plat dessert = new Plat("Tiramisu", 3.0, Category.DESSERT);
        dessert.addIngredient(new Ingredient("Mascarpone", 2.0));

        Menu menu = new Menu(starter, mainCourse, dessert);

        Commande commande = new Commande("Awa Diop", "12 rue des Lilas", "0612345678");
        commande.addLine(new LigneDeCommande(mainCourse, 2));
        commande.addLine(new LigneDeCommande(dessert, 1));

        Degustation wine = new Degustation("Vin rouge", 25.0);
        Degustation champagne = new Degustation("Champagne", 40.0);
        wine.display();
        champagne.display();

        Recette recette = new Recette();
        recette.addBilledItem(menu);
        recette.addBilledItem(commande);
        recette.addBilledItem(wine);
        recette.addBilledItem(champagne);
        recette.display();
    }
}