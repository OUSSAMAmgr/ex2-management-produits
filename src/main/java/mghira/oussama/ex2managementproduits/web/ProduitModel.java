package mghira.oussama.ex2managementproduits.web;

import mghira.oussama.ex2managementproduits.metier.entities.Produit;

import java.util.ArrayList;
import java.util.List;

public class ProduitModel {
    private String motCle="";
    private List<Produit> produits=new ArrayList<>();

    public String getMotCle() {
        return motCle;
    }

    public void setMotCle(String motCle) {
        this.motCle = motCle;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }
}
