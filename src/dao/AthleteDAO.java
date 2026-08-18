package dao;
import model.Athlete;
import model.Pays;
import model.Discipline;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AthleteDAO {
    public void ajouterAthlete(Athlete a){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO Athlete(nom,prenom,sexe,dateNaissance,idPays,idDiscipline) VALUES(?,?,?,?,?,?)";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,a.getNom());
            ps.setString(2,a.getPrenom());
            ps.setString(3,a.getSexe());
            ps.setDate(4,a.getDateNaissance());
            ps.setInt(5,a.getPays().getIdPays());
            ps.setInt(6,a.getDiscipline().getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Athlète ajouté avec succès.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void modifierAthlete(Athlete a){

        Connection con = BD.getConnexion();

        String sql = "UPDATE Athlete SET nom=?, prenom=?, sexe=?, dateNaissance=?, idPays=?, idDiscipline=? WHERE idAthlete=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,a.getNom());
            ps.setString(2,a.getPrenom());
            ps.setString(3,a.getSexe());
            ps.setDate(4,a.getDateNaissance());
            ps.setInt(5,a.getPays().getIdPays());
            ps.setInt(6,a.getDiscipline().getIdDiscipline());
            ps.setInt(7,a.getIdAthlete());

            ps.executeUpdate();

            System.out.println("Athlète modifié.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void supprimerAthlete(int idAthlete){

        Connection con = BD.getConnexion();

        String sql = "DELETE FROM Athlete WHERE idAthlete=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idAthlete);

            ps.executeUpdate();

            System.out.println("Athlète supprimé.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Athlete rechercherAthlete(int idAthlete){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Athlete WHERE idAthlete=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,idAthlete);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Athlete a = new Athlete();

                a.setIdAthlete(rs.getInt("idAthlete"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setSexe(rs.getString("sexe"));
                a.setDateNaissance(rs.getDate("dateNaissance"));

                Pays p = new Pays();
                p.setIdPays(rs.getInt("idPays"));

                Discipline d = new Discipline();
                d.setIdDiscipline(rs.getInt("idDiscipline"));

                a.setPays(p);
                a.setDiscipline(d);

                return a;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Athlete> afficherAthletes(){

        List<Athlete> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Athlete";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Athlete a = new Athlete();

                a.setIdAthlete(rs.getInt("idAthlete"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setSexe(rs.getString("sexe"));
                a.setDateNaissance(rs.getDate("dateNaissance"));

                Pays p = new Pays();
                p.setIdPays(rs.getInt("idPays"));

                Discipline d = new Discipline();
                d.setIdDiscipline(rs.getInt("idDiscipline"));

                a.setPays(p);
                a.setDiscipline(d);

                liste.add(a);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }

}
