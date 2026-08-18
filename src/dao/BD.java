package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BD {

    public static Connection getConnexion() {

        String URL = "jdbc:mysql://localhost:3306/joj_dakar2026";
        String Username = "root";
        String password = "";

        Connection connect = null;

        try {

            connect = DriverManager.getConnection(URL, Username, password);

            System.out.println("Connexion établie");

        } catch (SQLException e) {
            System.out.println("Erreur de connexion");
            System.out.println(e.getMessage());
        }

        return connect;
    }
}
