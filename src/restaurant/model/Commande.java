package restaurant.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Commande implements IBillable {

    private static final int MIN_LINES_FOR_FREE_LINE = 3;

    private String customerName;
    private String address;
    private String phoneNumber;
    private final List<LigneDeCommande> lines;

    public Commande(String customerName, String address, String phoneNumber) {
        setCustomerName(customerName);
        setAddress(address);
        setPhoneNumber(phoneNumber);
        this.lines = new ArrayList<>();
    }

    public Commande(String customerName, String address, String phoneNumber, List<LigneDeCommande> lines) {
        this(customerName, address, phoneNumber);
        if (lines != null) {
            for (LigneDeCommande line : lines) {
                addLine(line);
            }
        }
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        checkNotBlank(customerName, "Le nom du client");
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        checkNotBlank(address, "L'adresse");
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        checkNotBlank(phoneNumber, "Le numéro de téléphone");
        this.phoneNumber = phoneNumber;
    }

    public List<LigneDeCommande> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public void addLine(LigneDeCommande line) {
        if (line == null) {
            throw new IllegalArgumentException("La ligne de commande ne peut pas être nulle");
        }
        lines.add(line);
    }

    public boolean removeLine(LigneDeCommande line) {
        return lines.remove(line);
    }

    /**
     * Prix de la commande : somme des lignes, moins la ligne la moins chère
     * à partir de trois lignes.
     */
    @Override
    public double getTotalPrice() {
        double total = 0;
        double cheapest = Double.MAX_VALUE;
        for (LigneDeCommande line : lines) {
            double linePrice = line.getPrice();
            total += linePrice;
            if (linePrice < cheapest) {
                cheapest = linePrice;
            }
        }
        if (lines.size() >= MIN_LINES_FOR_FREE_LINE) {
            total -= cheapest;
        }
        return total;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        String newLine = System.lineSeparator();
        StringBuilder builder = new StringBuilder("Commande de ").append(customerName)
                .append(" (").append(address).append(", ").append(phoneNumber).append(") :")
                .append(newLine);
        for (LigneDeCommande line : lines) {
            builder.append("  ").append(line).append(newLine);
        }
        return builder.append("  Total : ").append(getTotalPrice()).append(" EUR").toString();
    }

    private static void checkNotBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " ne peut pas être vide");
        }
    }
}