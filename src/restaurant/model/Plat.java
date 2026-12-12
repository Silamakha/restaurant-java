package restaurant.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Plat proposé par un restaurant.
 */
public class Plat {

    private String title;
    private double flatFee;
    private Category category;
    private final List<Ingredient> ingredients;

    public Plat(String title, double flatFee, Category category) {
        setTitle(title);
        setFlatFee(flatFee);
        setCategory(category);
        this.ingredients = new ArrayList<>();
    }

    public Plat(String title, double price, Category category, List<Ingredient> ingredients) {
        this(title, price, category);
        if (ingredients != null) {
            this.ingredients.addAll(ingredients);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Le titre d'un plat ne peut pas être vide");
        }
        this.title = title;
    }

    public double getFlatFee() {
        return flatFee;
    }

    public void setFlatFee(double flatFee) {
        if (flatFee < 0) {
            throw new IllegalArgumentException("Le forfait ne peut pas être négatif");
        }
        this.flatFee = flatFee;
    }
    
    /**
    * Prix calculé : somme des prix unitaires des ingrédients + forfait.
    */
   public double getPrice() {
       double total = flatFee;
       for (Ingredient ingredient : ingredients) {
           total += ingredient.getUnitPrice();
       }
       return total;
   }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("La catégorie ne peut pas être nulle");
        }
        this.category = category;
    }

    /**
     * Retourne une vue non modifiable des ingrédients (protège l'encapsulation).
     */
    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public void addIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException("L'ingrédient ne peut pas être nul");
        }
        ingredients.add(ingredient);
    }

    /**
     * @return true si l'ingrédient était présent et a été retiré
     */
    public boolean removeIngredient(Ingredient ingredient) {
        return ingredients.remove(ingredient);
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return title + " [" + category.getLabel() + "] " + getPrice() + " EUR, ingrédients : " + ingredients;
    }
}