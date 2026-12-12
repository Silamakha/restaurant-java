package restaurant.model;

public class LigneDeCommande {

    private Plat plat;
    private int quantity;

    public LigneDeCommande(Plat plat, int quantity) {
        setPlat(plat);
        setQuantity(quantity);
    }

    public Plat getPlat() {
        return plat;
    }

    public void setPlat(Plat plat) {
        if (plat == null) {
            throw new IllegalArgumentException("Le plat ne peut pas être nul");
        }
        this.plat = plat;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive");
        }
        this.quantity = quantity;
    }

    /**
     * Prix de la ligne : prix du plat multiplié par la quantité.
     */
    public double getPrice() {
        return plat.getPrice() * quantity;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return quantity + " x " + plat.getTitle() + " = " + getPrice() + " EUR";
    }
}