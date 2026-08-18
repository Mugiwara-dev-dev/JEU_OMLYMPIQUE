package service;

import dao.BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IStatistiqueServiceImple implements IStatistiqueService {

    @Override
    public void afficherStatistiques() {

        Connection con = BD.getConnexion();

        try {

            // Nombre de pays
            String sqlPays = "SELECT COUNT(*) FROM pays";
            PreparedStatement psPays = con.prepareStatement(sqlPays);
            ResultSet rsPays = psPays.executeQuery();

            if (rsPays.next()) {
                System.out.println("Nombre de pays : " + rsPays.getInt(1));
            }


            // Nombre d'athlètes
            String sqlAthletes = "SELECT COUNT(*) FROM athlete";
            PreparedStatement psAthletes = con.prepareStatement(sqlAthletes);
            ResultSet rsAthletes = psAthletes.executeQuery();

            if (rsAthletes.next()) {
                System.out.println("Nombre d'athlètes : " + rsAthletes.getInt(1));
            }


            // Nombre de disciplines
            String sqlDisciplines = "SELECT COUNT(*) FROM discipline";
            PreparedStatement psDisciplines = con.prepareStatement(sqlDisciplines);
            ResultSet rsDisciplines = psDisciplines.executeQuery();

            if (rsDisciplines.next()) {
                System.out.println("Nombre de disciplines : " + rsDisciplines.getInt(1));
            }


            // Nombre de compétitions
            String sqlCompetitions = "SELECT COUNT(*) FROM competition";
            PreparedStatement psCompetitions = con.prepareStatement(sqlCompetitions);
            ResultSet rsCompetitions = psCompetitions.executeQuery();

            if (rsCompetitions.next()) {
                System.out.println("Nombre de compétitions : " + rsCompetitions.getInt(1));
            }


            // Nombre de résultats
            String sqlResultats = "SELECT COUNT(*) FROM resultat";
            PreparedStatement psResultats = con.prepareStatement(sqlResultats);
            ResultSet rsResultats = psResultats.executeQuery();

            if (rsResultats.next()) {
                System.out.println("Nombre de résultats : " + rsResultats.getInt(1));
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }

    @Override
    public void afficherTableauMedaille() {

        Connection con = BD.getConnexion();

        String sql = """
            SELECT 
                p.nomPays,
                SUM(CASE WHEN r.rang = 1 THEN 1 ELSE 0 END) AS orMedaille,
                SUM(CASE WHEN r.rang = 2 THEN 1 ELSE 0 END) AS argent,
                SUM(CASE WHEN r.rang = 3 THEN 1 ELSE 0 END) AS bronze,
                COUNT(CASE WHEN r.rang IN (1,2,3) THEN 1 END) AS total
            FROM pays p
            JOIN athlete a ON p.idPays = a.idPays
            JOIN resultat r ON a.idAthlete = r.idAthlete
            GROUP BY p.idPays, p.nomPays
            ORDER BY orMedaille DESC, argent DESC, bronze DESC
            """;

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================");
            System.out.println("           TABLEAU DES MEDAILLES");
            System.out.println("==============================================");
            System.out.printf("%-15s %-8s %-10s %-8s %-8s%n",
                    "Pays", "Or", "Argent", "Bronze", "Total");
            System.out.println("----------------------------------------------");

            while (rs.next()) {

                String pays = rs.getString("nomPays");
                int or = rs.getInt("orMedaille");
                int argent = rs.getInt("argent");
                int bronze = rs.getInt("bronze");
                int total = rs.getInt("total");

                System.out.printf("%-15s %-8d %-10d %-8d %-8d%n",
                        pays, or, argent, bronze, total);
            }

            System.out.println("==============================================");

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}
