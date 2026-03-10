package mghira.oussama.ex2managementproduits.metier.entities;

import java.io.Serializable;

public class Produit implements Serializable {
    private long id;
    private String designation;
    private double prix;
    private int quantity;

    public Produit() {
    }

    public Produit(String designation, double prix, int quantity) {
        this.designation = designation;
        this.quantity = quantity;
        this.prix = prix;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", designation='" + designation + '\'' +
                ", prix=" + prix +
                ", quantity=" + quantity +
                '}';
    }
}
