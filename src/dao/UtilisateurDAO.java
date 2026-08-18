package dao;

import model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UtilisateurDAO {
    public Utilisateur connexion(String login, String motDePasse){

        Connection con = BD.getConnexion();

        String sql = "SELECT * FROM Utilisateur WHERE login=? AND motDePasse=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, login);
            ps.setString(2, motDePasse);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Utilisateur u = new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNomComplet(rs.getString("nomComplet"));
                u.setLogin(rs.getString("login"));
                u.setMotDePasse(rs.getString("motDePasse"));
                u.setRole(rs.getString("role"));

                return u;
            }

        }catch(SQLException e){

            System.out.println(e.getMessage());
        }

        return null;
    }


    public void ajouterUtilisateur(Utilisateur u){

        Connection con = BD.getConnexion();

        String sql = "INSERT INTO Utilisateur(nomComplet,login,motDePasse,role) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,u.getNomComplet());
            ps.setString(2,u.getLogin());
            ps.setString(3,u.getMotDePasse());
            ps.setString(4,u.getRole());

            ps.executeUpdate();

            System.out.println("Utilisateur ajouté");

        }catch(SQLException e){

            System.out.println(e.getMessage());
        }

    }

    public void modifierUtilisateur(Utilisateur u){

        Connection con = BD.getConnexion();

        String sql="UPDATE Utilisateur SET nomComplet=?, login=?, motDePasse=?, role=? WHERE idUtilisateur=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,u.getNomComplet());
            ps.setString(2,u.getLogin());
            ps.setString(3,u.getMotDePasse());
            ps.setString(4,u.getRole());
            ps.setInt(5,u.getIdUtilisateur());

            ps.executeUpdate();

            System.out.println("Utilisateur modifié.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }


    public void supprimerUtilisateur(int idUtilisateur){

        Connection con=BD.getConnexion();

        String sql="DELETE FROM Utilisateur WHERE idUtilisateur=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,idUtilisateur);

            ps.executeUpdate();

            System.out.println("Utilisateur supprimé.");

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public Utilisateur rechercherUtilisateur(int idUtilisateur){

        Connection con=BD.getConnexion();

        String sql="SELECT * FROM Utilisateur WHERE idUtilisateur=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,idUtilisateur);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Utilisateur u=new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNomComplet(rs.getString("nomComplet"));
                u.setLogin(rs.getString("login"));
                u.setMotDePasse(rs.getString("motDePasse"));
                u.setRole(rs.getString("role"));

                return u;

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return null;
    }

    public List<Utilisateur> afficherUtilisateurs(){

        List<Utilisateur> liste=new ArrayList<>();

        Connection con=BD.getConnexion();

        String sql="SELECT * FROM Utilisateur";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Utilisateur u=new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNomComplet(rs.getString("nomComplet"));
                u.setLogin(rs.getString("login"));
                u.setMotDePasse(rs.getString("motDePasse"));
                u.setRole(rs.getString("role"));

                liste.add(u);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return liste;
    }
}
