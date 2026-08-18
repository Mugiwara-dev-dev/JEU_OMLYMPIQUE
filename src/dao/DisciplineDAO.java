package dao;
import model.Discipline;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class DisciplineDAO {
    public void ajouterDiscipline(Discipline d){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO Discipline(nomDiscipline, description) VALUES(?,?)";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());

            ps.executeUpdate();

            System.out.println("Discipline ajoutée avec succès.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void modifierDiscipline(Discipline d){

        Connection con = BD.getConnexion();

        String sql = "UPDATE Discipline SET nomDiscipline=?, description=? WHERE idDiscipline=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());
            ps.setInt(3, d.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Discipline modifiée.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void supprimerDiscipline(int idDiscipline){

        Connection con = BD.getConnexion();

        String sql = "DELETE FROM Discipline WHERE idDiscipline=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idDiscipline);

            ps.executeUpdate();

            System.out.println("Discipline supprimée.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Discipline rechercherDiscipline(int idDiscipline){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Discipline WHERE idDiscipline=?";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idDiscipline);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Discipline d = new Discipline();

                d.setIdDiscipline(rs.getInt("idDiscipline"));
                d.setNomDiscipline(rs.getString("nomDiscipline"));
                d.setDescription(rs.getString("description"));

                return d;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Discipline> afficherDisciplines(){

        List<Discipline> liste = new ArrayList<>();

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Discipline";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Discipline d = new Discipline();

                d.setIdDiscipline(rs.getInt("idDiscipline"));
                d.setNomDiscipline(rs.getString("nomDiscipline"));
                d.setDescription(rs.getString("description"));

                liste.add(d);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }


}
