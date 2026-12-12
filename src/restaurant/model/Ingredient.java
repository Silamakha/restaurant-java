package restaurant.model;

import java.util.Objects;

/**
 * Ingrédient utilisable en cuisine.
 */

public class Ingredient {

    private String label;
    private double unitPrice;

    public Ingredient(String label, double unitPrice) {
        setLabel(label);
        setUnitPrice(unitPrice);
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Le label d'un ingrédient ne peut pas être vide");
        }
        this.label = label;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Le prix unitaire ne peut pas être négatif");
        }
        this.unitPrice = unitPrice;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return label + " (" + unitPrice + " EUR)";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Ingredient that = (Ingredient) other;
        return label.equals(that.label) && Double.compare(unitPrice, that.unitPrice) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, unitPrice);
    }
}