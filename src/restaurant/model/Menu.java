package restaurant.model;

public class Menu implements IBillable{

    private Plat starter;
    private Plat mainCourse;
    private Plat dessert;

    /**
     * Menu réduit au plat principal.
     */
    public Menu(Plat mainCourse) {
        this(null, mainCourse, null);
    }

    /**
     * L'entrée et le dessert sont optionnels (null si absents), le plat principal est obligatoire.
     */
    public Menu(Plat starter, Plat mainCourse, Plat dessert) {
        setStarter(starter);
        setMainCourse(mainCourse);
        setDessert(dessert);
    }

    public Plat getStarter() {
        return starter;
    }

    public void setStarter(Plat starter) {
        if (starter != null) {
            checkCategory(starter, Category.STARTER);
        }
        this.starter = starter;
    }

    public Plat getMainCourse() {
        return mainCourse;
    }

    public void setMainCourse(Plat mainCourse) {
        checkCategory(mainCourse, Category.MAIN_COURSE);
        this.mainCourse = mainCourse;
    }

    public Plat getDessert() {
        return dessert;
    }

    public void setDessert(Plat dessert) {
        if (dessert != null) {
            checkCategory(dessert, Category.DESSERT);
        }
        this.dessert = dessert;
    }

    public boolean hasStarter() {
        return starter != null;
    }

    public boolean hasDessert() {
        return dessert != null;
    }

    /**
     * Prix total : somme des prix des plats présents.
     */
    @Override
    public double getTotalPrice() {
        double total = mainCourse.getPrice();
        if (hasStarter()) {
            total += starter.getPrice();
        }
        if (hasDessert()) {
            total += dessert.getPrice();
        }
        return total;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        String newLine = System.lineSeparator();
        StringBuilder builder = new StringBuilder("Menu :").append(newLine);
        if (hasStarter()) {
            builder.append("  ").append(starter).append(newLine);
        }
        builder.append("  ").append(mainCourse).append(newLine);
        if (hasDessert()) {
            builder.append("  ").append(dessert).append(newLine);
        }
        return builder.append("  Prix total : ").append(getTotalPrice()).append(" EUR").toString();
    }

    private static void checkCategory(Plat plat, Category expected) {
        if (plat == null) {
            throw new IllegalArgumentException("Le plat ne peut pas être nul");
        }
        if (plat.getCategory() != expected) {
            throw new IllegalArgumentException("Le plat doit être de catégorie " + expected.getLabel());
        }
    }
}