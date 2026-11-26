package DAO;

import config.Connexion;
import model.Proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
//LECTURE //
public class ProprietaireDAO {
    public ArrayList<Proprietaire>getproprietaires(){
        ArrayList<Proprietaire>proprietaires=new ArrayList<>();
        String sql ="select id,nom,prenom,adress from proprietaire";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                int id= rs.getInt("id");
                String nom= rs.getString("nom");
                String prenom= rs.getString("prenom");
                String adress=rs.getString("adress");
                Proprietaire p = new Proprietaire(id,nom,prenom,adress);
                proprietaires.add(p);
            }
        }catch (SQLException ex){
            System.out.println("Erreur: "+ex.getMessage());
        }
        return proprietaires;
    }
//    rechercher  / ECRITURE//
    public Proprietaire rechercherproprietaire(int id){
        ArrayList<Proprietaire>proprietaires=new ArrayList<>();
        String sql ="select nom,prenom,adress from proprietaire where id=?";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String nom= rs.getString("nom");
                String prenom= rs.getString("prenom");
                String adress=rs.getString("adress");
                Proprietaire p = new Proprietaire(id,nom,prenom,adress);
                return p;

            }
        }catch (SQLException ex){
            System.out.println("Erreur: "+ex.getMessage());
        }
        return null;
    }
//    create   //
    public void ajouter(Proprietaire p){
        String sql = "INSERT INTO proprietaire(nom,prenom,adress) VALUES(?,?,?)";
        try (Connection cn = Connexion.ouvrir();
        PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1, p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdress());
            ps.executeUpdate();

        }catch (SQLException ex){
            System.out.println("Erreur: "+ex.getMessage());
        }

    }
//    modifier  //
public void modifier(Proprietaire p){
    String sql = "UPDATE proprietaire SET nom=?, prenom=?, adress=? WHERE id=?";
    try (Connection cn = Connexion.ouvrir();
         PreparedStatement ps = cn.prepareStatement(sql)){
        ps.setString(1, p.getNom());
        ps.setString(2,p.getPrenom());
        ps.setString(3,p.getAdress());
        ps.setInt(4,p.getId());
        ps.executeUpdate();

    }catch (SQLException ex){
        System.out.println("Erreur: "+ex.getMessage());
    }

}
/// suprimer  //
    public void suprimer(Proprietaire p){
        String sql = "DELETE FROM proprietaire WHERE id=?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1,p.getId());
            ps.executeUpdate();

        }catch (SQLException ex){
            System.out.println("Erreur: "+ex.getMessage());
        }

    }
}
