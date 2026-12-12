package restaurant.app;

import restaurant.model.Category;
import restaurant.model.Commande;
import restaurant.model.IBillable;
import restaurant.model.Ingredient;
import restaurant.model.LigneDeCommande;
import restaurant.model.Menu;
import restaurant.model.Plat;
import restaurant.model.Recette;

public class Main_Step4 {

    public static void main(String[] args) {
        Plat starter = new Plat("Salade caprese", 2.0, Category.STARTER);
        starter.addIngredient(new Ingredient("Tomate", 1.5));
        Plat mainCourse = new Plat("Pizza margherita", 5.0, Category.MAIN_COURSE);
        mainCourse.addIngredient(new Ingredient("Mozzarella", 2.5));
        Plat dessert = new Plat("Tiramisu", 3.0, Category.DESSERT);
        dessert.addIngredient(new Ingredient("Mascarpone", 2.0));

        Menu menu = new Menu(starter, mainCourse, dessert);

        Commande smallOrder = new Commande("Awa Diop", "12 rue des Lilas", "0612345678");
        smallOrder.addLine(new LigneDeCommande(mainCourse, 2));
        smallOrder.addLine(new LigneDeCommande(dessert, 1));
        smallOrder.display();

        Commande bigOrder = new Commande("Moussa Fall", "5 avenue de la Paix", "0699887766");
        bigOrder.addLine(new LigneDeCommande(mainCourse, 2));
        bigOrder.addLine(new LigneDeCommande(dessert, 1));
        bigOrder.addLine(new LigneDeCommande(starter, 1));
        bigOrder.display();

        IBillable cookingClass = () -> 3 * 40.0;

        Recette recette = new Recette();
        recette.addBilledItem(menu);
        recette.addBilledItem(smallOrder);
        recette.addBilledItem(bigOrder);
        recette.addBilledItem(cookingClass); 
        recette.display();
    }
}