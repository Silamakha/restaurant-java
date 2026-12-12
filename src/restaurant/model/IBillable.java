package restaurant.model;

/**
 * Élément facturable par le restaurant (menu, commande, et futurs types).
 */
@FunctionalInterface
public interface IBillable {

    double getTotalPrice();
}