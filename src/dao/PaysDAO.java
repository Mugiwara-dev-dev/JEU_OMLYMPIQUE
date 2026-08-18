package dao;

import model.Pays;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaysDAO {
    public void ajouterPays(Pays p){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO Pays(nomPays, continent) VALUES(?,?)";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());

            ps.executeUpdate();

            System.out.println("Pays ajouté avec succès.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void modifierPays(Pays p){

        Connection con = BD.getConnexion();

        String sql = "UPDATE Pays SET nomPays=?, continent=? WHERE idPays=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());
            ps.setInt(3, p.getIdPays());

            ps.executeUpdate();

            System.out.println("Pays modifié.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void supprimerPays(int idPays){

        Connection con = BD.getConnexion();

        String sql = "DELETE FROM Pays WHERE idPays=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idPays);

            ps.executeUpdate();

            System.out.println("Pays supprimé.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Pays rechercherPays(int idPays){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Pays WHERE idPays=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idPays);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Pays p = new Pays();

                p.setIdPays(rs.getInt("idPays"));
                p.setNomPays(rs.getString("nomPays"));
                p.setContinent(rs.getString("continent"));

                return p;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Pays> afficherPays(){

        List<Pays> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Pays";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Pays p = new Pays();

                p.setIdPays(rs.getInt("idPays"));
                p.setNomPays(rs.getString("nomPays"));
                p.setContinent(rs.getString("continent"));

                liste.add(p);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }
}
