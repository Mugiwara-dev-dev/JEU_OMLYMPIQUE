package dao;

import model.Competition;
import model.Discipline;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CompetitionDAO {
    public void ajouterCompetition(Competition c){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO competition(nomCompetition,dateCompetition,lieu,idDiscipline) VALUES(?,?,?,?)";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,c.getNomCompetition());
            ps.setDate(2,c.getDateCompetition());
            ps.setString(3,c.getLieu());
            ps.setInt(4,c.getDiscipline().getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Compétition ajoutée avec succès.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void modifierCompetition(Competition c){

        Connection con = BD.getConnexion();

        String sql = "UPDATE competition SET nomCompetition=?, dateCompetition=?, lieu=?, idDiscipline=? WHERE idCompetition=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,c.getNomCompetition());
            ps.setDate(2,c.getDateCompetition());
            ps.setString(3,c.getLieu());
            ps.setInt(4,c.getDiscipline().getIdDiscipline());
            ps.setInt(5,c.getIdCompetition());

            ps.executeUpdate();

            System.out.println("Compétition modifiée.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void supprimerCompetition(int idCompetition){

        Connection con = BD.getConnexion();

        String sql = "DELETE FROM competition WHERE idCompetition=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idCompetition);

            ps.executeUpdate();

            System.out.println("Compétition supprimée.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Competition rechercherCompetition(int idCompetition){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM competition WHERE idCompetition=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idCompetition);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Competition c = new Competition();

                c.setIdCompetition(rs.getInt("idCompetition"));
                c.setNomCompetition(rs.getString("nomCompetition"));
                c.setDateCompetition(rs.getDate("dateCompetition"));
                c.setLieu(rs.getString("lieu"));

                Discipline d = new Discipline();
                d.setIdDiscipline(rs.getInt("idDiscipline"));

                c.setDiscipline(d);

                return c;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Competition> afficherCompetitions(){

        List<Competition> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM competition";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Competition c = new Competition();

                c.setIdCompetition(rs.getInt("idCompetition"));
                c.setNomCompetition(rs.getString("nomCompetition"));
                c.setDateCompetition(rs.getDate("dateCompetition"));
                c.setLieu(rs.getString("lieu"));

                Discipline d = new Discipline();
                d.setIdDiscipline(rs.getInt("idDiscipline"));

                c.setDiscipline(d);

                liste.add(c);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }
}
