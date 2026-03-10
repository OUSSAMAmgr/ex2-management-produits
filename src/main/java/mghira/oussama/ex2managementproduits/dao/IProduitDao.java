package mghira.oussama.ex2managementproduits.dao;

import mghira.oussama.ex2managementproduits.metier.entities.Produit;

import java.util.List;

public interface IProduitDao {
    public Produit saveProduit(Produit p);
    public List<Produit> produitsParMc(String mc);
    public Produit getProduit(long id);
    public Produit updateProduit(Produit p);
    public void deleteProduit(long id);

}
