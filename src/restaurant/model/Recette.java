package restaurant.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Recette du jour : ne connaît que l'interface IBillable, donc aucun
 * changement n'est nécessaire quand de nouveaux types facturables apparaissent.
 */
public class Recette {

    private final List<IBillable> billedItems;

    public Recette() {
        this.billedItems = new ArrayList<>();
    }

    public List<IBillable> getBilledItems() {
        return Collections.unmodifiableList(billedItems);
    }

    public void addBilledItem(IBillable item) {
        if (item == null) {
            throw new IllegalArgumentException("L'élément facturé ne peut pas être nul");
        }
        billedItems.add(item);
    }

    public boolean removeBilledItem(IBillable item) {
        return billedItems.remove(item);
    }

    /**
     * Recette du jour : somme des prix de tous les éléments facturés.
     */
    public double getTotalRevenue() {
        double total = 0;
        for (IBillable item : billedItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void display() {
        System.out.println("Recette du jour : " + billedItems.size()
                + " élément(s) facturé(s), total " + getTotalRevenue() + " EUR");
    }
}