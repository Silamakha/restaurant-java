package restaurant.model;


/**
 * Catégories possibles d'un plat.
 */
public enum Category {
    STARTER("Entrée"),
    MAIN_COURSE("Plat principal"),
    DESSERT("Dessert");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}