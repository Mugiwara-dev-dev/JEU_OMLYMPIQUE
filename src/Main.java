import model.Utilisateur;
import service.IAuthService;
import service.IAuthServiceImple;
import service.IMenuImple;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        IAuthService auth = new IAuthServiceImple();

        boolean quitter = false;

        while (!quitter) {

            Utilisateur utilisateur;

            do {

                System.out.println("\n========== CONNEXION ==========");

                System.out.print("Login : ");
                String login = scanner.next();

                System.out.print("Mot de passe : ");
                String motDePasse = scanner.next();

                utilisateur = auth.connexion(login, motDePasse);

                if (utilisateur == null) {
                    System.out.println("Login ou mot de passe incorrect.");
                }

            } while (utilisateur == null);


            IMenuImple menu = new IMenuImple(utilisateur);

            int choix = menu.menuPrincipal();

            if (choix == 8) {

                auth.deconnexion();

                System.out.println("Retour à la connexion...");

            } else if (choix == 9) {

                quitter = true;
                auth.deconnexion();

                System.out.println("Au revoir...");

            }
        }

        scanner.close();
    }
}