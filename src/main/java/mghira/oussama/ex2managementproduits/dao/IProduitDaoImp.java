package mghira.oussama.ex2managementproduits.dao;

import mghira.oussama.ex2managementproduits.metier.entities.Produit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IProduitDaoImp implements IProduitDao{
    @Override
    public Produit saveProduit(Produit p) {
        String q1="insert into produits (designation,prix,quantity) values (?,?,?)";
        Connection conn=SingletonConnection.getConnection();
        try {
            PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1,p.getDesignation());
            ps.setDouble(2,p.getPrix());
            ps.setInt(3,p.getQuantity());
            ps.executeUpdate();
            ps.close();
            String q2="select MAX(id) as max_id  from produits";
            PreparedStatement ps2= conn.prepareStatement(q2);
            ResultSet rs=ps2.executeQuery();

            while(rs.next()){
                p.setId(rs.getLong("max_id"));
            }
            rs.close();
            ps2.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return p;
    }

    @Override
    public List<Produit> produitsParMc(String mc) {
        List<Produit> produits = new ArrayList<>();
        Connection conn=SingletonConnection.getConnection();
        String q1= "select * from produits where designation like ?";
        try {
            PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1,mc);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Produit p= new Produit(rs.getString("designation"),rs.getDouble("prix"),rs.getInt("quantity"));
                p.setId(rs.getLong("id"));
                produits.add(p);

            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return produits;
    }

    @Override
    public Produit getProduit(long id) {
       String selectpQuery="select * from produits where id=?";
       Connection conn=SingletonConnection.getConnection();
       Produit p=null;
        PreparedStatement ps= null;
        try {
            ps = conn.prepareStatement(selectpQuery);
            ps.setLong(1,id);
            ResultSet rs=ps.executeQuery();
            if (rs.next()){
                p=new Produit();
                p.setId(rs.getLong("id"));
                p.setDesignation(rs.getString("designation"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantity(rs.getInt("quantity"));
            }
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return p;
    }

    @Override
    public Produit updateProduit(Produit p) {
        String q1="update produits set designation=?,prix=?,quantity=? where id=?";
        Connection conn=SingletonConnection.getConnection();
        try {
            PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1,p.getDesignation());
            ps.setDouble(2,p.getPrix());
            ps.setInt(3,p.getQuantity());
            ps.setLong(4,p.getId());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return p;
    }

    @Override
    public void deleteProduit(long id) {
        String deleteQuery="delete from produits where id=?";
        Connection conn=SingletonConnection.getConnection();
        try {
            PreparedStatement ps=conn.prepareStatement(deleteQuery);
            ps.setLong(1,id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
