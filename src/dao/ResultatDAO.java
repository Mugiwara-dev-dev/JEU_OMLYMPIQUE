package dao;

import model.Athlete;
import model.Competition;
import model.Resultat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ResultatDAO {
    public void ajouterResultat(Resultat r){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO resultat(idAthlete,idCompetition,score,rang) VALUES(?,?,?,?)";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,r.getAthlete().getIdAthlete());
            ps.setInt(2,r.getCompetition().getIdCompetition());
            ps.setDouble(3,r.getScore());
            ps.setInt(4,r.getRang());

            ps.executeUpdate();

            System.out.println("Résultat ajouté avec succès.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void modifierResultat(Resultat r){

        Connection con = BD.getConnexion();

        String sql = "UPDATE resultat SET idAthlete=?, idCompetition=?, score=?, rang=? WHERE idResultat=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,r.getAthlete().getIdAthlete());
            ps.setInt(2,r.getCompetition().getIdCompetition());
            ps.setDouble(3,r.getScore());
            ps.setInt(4,r.getRang());
            ps.setInt(5,r.getIdResultat());

            ps.executeUpdate();

            System.out.println("Résultat modifié.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void supprimerResultat(int idResultat){

        Connection con = BD.getConnexion();

        String sql = "DELETE FROM resultat WHERE idResultat=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idResultat);

            ps.executeUpdate();

            System.out.println("Résultat supprimé.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Resultat rechercherResultat(int idResultat){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM resultat WHERE idResultat=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idResultat);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Resultat r = new Resultat();

                r.setIdResultat(rs.getInt("idResultat"));
                r.setScore(rs.getDouble("score"));
                r.setRang(rs.getInt("rang"));

                Athlete a = new Athlete();
                a.setIdAthlete(rs.getInt("idAthlete"));

                Competition c = new Competition();
                c.setIdCompetition(rs.getInt("idCompetition"));

                r.setAthlete(a);
                r.setCompetition(c);

                return r;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Resultat> afficherResultats(){

        List<Resultat> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM resultat";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Resultat r = new Resultat();

                r.setIdResultat(rs.getInt("idResultat"));
                r.setScore(rs.getDouble("score"));
                r.setRang(rs.getInt("rang"));

                Athlete a = new Athlete();
                a.setIdAthlete(rs.getInt("idAthlete"));

                Competition c = new Competition();
                c.setIdCompetition(rs.getInt("idCompetition"));

                r.setAthlete(a);
                r.setCompetition(c);

                liste.add(r);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }

    public List<Resultat> classementCompetition(int idCompetition){

        List<Resultat> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT r.*, a.nom, a.prenom " +
                "FROM resultat r " +
                "JOIN athlete a ON r.idAthlete = a.idAthlete " +
                "WHERE r.idCompetition=? " +
                "ORDER BY r.rang ASC";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idCompetition);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Resultat r = new Resultat();

                r.setIdResultat(rs.getInt("idResultat"));
                r.setScore(rs.getDouble("score"));
                r.setRang(rs.getInt("rang"));

                Athlete a = new Athlete();

                a.setIdAthlete(rs.getInt("idAthlete"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));

                r.setAthlete(a);

                Competition c = new Competition();
                c.setIdCompetition(rs.getInt("idCompetition"));

                r.setCompetition(c);

                liste.add(r);
            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }
}
