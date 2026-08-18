package service;

import dao.UtilisateurDAO;
import model.Utilisateur;

public class IAuthServiceImple implements IAuthService {

    private Utilisateur utilisateurConnecte;

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @Override
    public Utilisateur connexion(String login, String motDePasse) {

        utilisateurConnecte = utilisateurDAO.connexion(login, motDePasse);

        if (utilisateurConnecte != null) {

            System.out.println("Connexion réussie !");
            System.out.println("Bienvenue " + utilisateurConnecte.getNomComplet());
            System.out.println("Rôle : " + utilisateurConnecte.getRole());

        } else {

            System.out.println("Login ou mot de passe incorrect.");
        }

        return utilisateurConnecte;
    }

    @Override
    public void deconnexion() {

        utilisateurConnecte = null;

        System.out.println("Déconnexion réussie.");
    }
}