package restaurant.model;

/**
 * Participation à une dégustation de vin ou de champagne (à consommer avec modération).
 */
public class Degustation implements IBillable {

    private String label;
    private double price;

    public Degustation(String label, double price) {
        setLabel(label);
        setPrice(price);
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Le label d'une dégustation ne peut pas être vide");
        }
        this.label = label;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Le tarif ne peut pas être négatif");
        }
        this.price = price;
    }

    @Override
    public double getTotalPrice() {
        return price;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Dégustation " + label + " : " + price + " EUR";
    }
}