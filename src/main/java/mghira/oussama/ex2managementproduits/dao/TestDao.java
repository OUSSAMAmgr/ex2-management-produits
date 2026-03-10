package mghira.oussama.ex2managementproduits.dao;

import mghira.oussama.ex2managementproduits.metier.entities.Produit;

import java.util.List;

public class TestDao {
    public static void main(String args[]){
        IProduitDao produitDao= new IProduitDaoImp();
//        Produit p1=produitDao.saveProduit(new Produit("pc hp g 830",2999,12));
//        Produit p2=produitDao.saveProduit(new Produit("tv samsung 21",1440,33));
//        Produit p3=produitDao.saveProduit(new Produit("mac 34",12999,2));
//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p3);
//        System.out.println("produits contien le mot cle mac ");
//        List<Produit> prds=produitDao.produitsParMc("%mac%");
//        for(Produit p : prds) System.out.println(p);
        produitDao.deleteProduit(30);
        List<Produit> prds=produitDao.produitsParMc("%");
        for(Produit p : prds) System.out.println(p);

    }

}
