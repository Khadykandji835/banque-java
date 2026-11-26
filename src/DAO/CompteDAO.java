package DAO;

import config.Connexion;
import model.Compte;
import model.Proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CompteDAO {
    public ArrayList<Compte>getComptes(){
        ArrayList<Compte> comptes=new ArrayList<>();
        String sql ="SELECT numero,solde,id_proprietaire FROM Compte";
        try(Connection cn= Connexion.ouvrir();
            PreparedStatement ps =cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String numero =rs.getString("numero");
                double solde = rs.getDouble("solde");
                int id_proprietaire = rs.getInt("id_proprietaire");
                Compte c = new Compte(numero,solde,id_proprietaire);
                comptes.add(c);
            }

        }catch (SQLException e){
            System.out.println("erreur: "+e.getMessage());
        }
        return comptes;
    }
    public void ajouter(Compte c){
        String sql = "INSERT INTO Compte(numero,solde,id_proprietaire) VALUES(?,?,?)";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1, c.getNumero());
            ps.setDouble(2,c.getSolde());
            ps.setInt(3,c.getId_proprietaire());
            ps.executeUpdate();

        }catch (SQLException e){
            System.out.println("Erreur: "+e.getMessage());
        }

    }
    public Compte rechercherCompte(String numero) {
        String sql = "SELECT numero, solde, id_proprietaire FROM compte WHERE numero = ?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                            rs.getString("numero");
                            rs.getDouble("solde");
                            rs.getInt("id_proprietaire");

                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return null;
    }

    public void modifier(Compte c) {
        String sql = "UPDATE compte SET solde=?,  WHERE numero=?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDouble(1, c.getSolde());
            ps.setString(2, c.getNumero());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
    public void supprimer(Compte c) {
        String sql = "DELETE FROM compte WHERE numero=?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNumero());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
    public ArrayList<Compte> getComptesParProprietaire(int id_proprietaire) {
        ArrayList<Compte> liste = new ArrayList<>();
        String sql = "SELECT numero, solde,  id_proprietaire FROM compte WHERE id_proprietaire = ?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id_proprietaire);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Compte(
                            rs.getString("numero"),
                            rs.getDouble("solde"),
                            rs.getInt("id_proprietaire")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return liste;
    }


}
