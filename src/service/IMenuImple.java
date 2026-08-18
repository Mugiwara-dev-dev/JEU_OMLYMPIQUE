package service;
import dao.UtilisateurDAO;
import model.Utilisateur;
import dao.PaysDAO;
import model.Pays;
import dao.DisciplineDAO;
import model.Discipline;
import dao.CompetitionDAO;
import model.Competition;
import dao.AthleteDAO;
import model.Athlete;
import dao.ResultatDAO;
import model.Resultat;
import java.util.List;
import java.util.Scanner;

public class IMenuImple implements IMenu{

    Scanner scanner = new Scanner(System.in);
    UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    PaysDAO paysDAO = new PaysDAO();
    DisciplineDAO disciplineDAO = new DisciplineDAO();
    CompetitionDAO competitionDAO = new CompetitionDAO();
    AthleteDAO athleteDAO = new AthleteDAO();
    ResultatDAO resultatDAO = new ResultatDAO();
    IStatistiqueService statistiqueService = new IStatistiqueServiceImple();

    private Utilisateur utilisateurConnecte;

    public IMenuImple(Utilisateur utilisateurConnecte) {

        this.utilisateurConnecte = utilisateurConnecte;

    }

    @Override
    public int menuPrincipal() {

        int choix;

        do {

            System.out.println("\n===================================");
            System.out.println(" JEUX OLYMPIQUES DE LA JEUNESSE ");
            System.out.println("===================================");

            System.out.println("1. Gestion des utilisateurs");
            System.out.println("2. Gestion des pays");
            System.out.println("3. Gestion des disciplines");
            System.out.println("4. Gestion des athlètes");
            System.out.println("5. Gestion des compétitions");
            System.out.println("6. Gestion des résultats");
            System.out.println("7. Statistiques");
            System.out.println("8. Déconnexion");
            System.out.println("9. Quitter");

            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix){

                case 1:

                    if(utilisateurConnecte.getRole()
                            .equalsIgnoreCase("admin")){

                        menuUtilisateur();

                    }else{

                        System.out.println("Accès refusé !");
                    }

                    break;

                case 2:
                    menuPays();
                    break;

                case 3:
                    menuDiscipline();
                    break;

                case 4:
                    menuAthlete();
                    break;

                case 5:
                    menuCompetition();
                    break;

                case 6:
                    menuResultat();
                    break;

                case 7:
                    menuStatistique();
                    break;

                case 8:
                    System.out.println("Déconnexion...");
                    break;

                case 9:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 8 && choix != 9);
        return choix;
    }
    @Override
    public void menuUtilisateur() {

        int choix;

        do {

            System.out.println("\n===== GESTION DES UTILISATEURS =====");
            System.out.println("1. Ajouter utilisateur");
            System.out.println("2. Modifier utilisateur");
            System.out.println("3. Supprimer utilisateur");
            System.out.println("4. Rechercher utilisateur");
            System.out.println("5. Afficher utilisateurs");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    ajouterUtilisateur();
                    break;

                case 2:
                    modifierUtilisateur();
                    break;

                case 3:
                    supprimerUtilisateur();
                    break;

                case 4:
                    rechercherUtilisateur();
                    break;

                case 5:
                    afficherUtilisateurs();
                    break;

                case 6:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 6);

    }


    @Override
    public void menuPays() {

        int choix;

        do {

            System.out.println("\n===== GESTION DES PAYS =====");
            System.out.println("1. Ajouter pays");
            System.out.println("2. Modifier pays");
            System.out.println("3. Supprimer pays");
            System.out.println("4. Rechercher pays");
            System.out.println("5. Afficher pays");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix){

                case 1:
                    ajouterPays();
                    break;

                case 2:
                    modifierPays();
                    break;

                case 3:
                    supprimerPays();
                    break;

                case 4:
                    rechercherPays();
                    break;

                case 5:
                    afficherPays();
                    break;

                case 6:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        }while(choix != 6);

    }

    @Override
    public void menuDiscipline() {

        int choix;

        do{

            System.out.println("\n===== GESTION DES DISCIPLINES =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Rechercher");
            System.out.println("5. Afficher");
            System.out.println("6. Retour");

            choix = scanner.nextInt();

            switch (choix){

                case 1:
                    ajouterDiscipline();
                    break;

                case 2:
                    modifierDiscipline();
                    break;

                case 3:
                    supprimerDiscipline();
                    break;

                case 4:
                    rechercherDiscipline();
                    break;

                case 5:
                    afficherDisciplines();
                    break;

            }

        }while(choix!=6);

    }

    @Override
    public void menuAthlete() {

        int choix;

        do{

            System.out.println("\n===== GESTION DES ATHLETES =====");
            System.out.println("1. Ajouter athlète");
            System.out.println("2. Modifier athlète");
            System.out.println("3. Supprimer athlète");
            System.out.println("4. Rechercher athlète");
            System.out.println("5. Afficher athlètes");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix){

                case 1:
                    ajouterAthlete();
                    break;

                case 2:
                    modifierAthlete();
                    break;

                case 3:
                    supprimerAthlete();
                    break;

                case 4:
                    rechercherAthlete();
                    break;

                case 5:
                    afficherAthletes();
                    break;

                case 6:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        }while(choix != 6);

    }

    @Override
    public void menuCompetition() {

        int choix;

        do{

            System.out.println("\n===== GESTION DES COMPETITIONS =====");
            System.out.println("1. Ajouter compétition");
            System.out.println("2. Modifier compétition");
            System.out.println("3. Supprimer compétition");
            System.out.println("4. Rechercher compétition");
            System.out.println("5. Afficher compétitions");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix){

                case 1:
                    ajouterCompetition();
                    break;

                case 2:
                    modifierCompetition();
                    break;

                case 3:
                    supprimerCompetition();
                    break;

                case 4:
                    rechercherCompetition();
                    break;

                case 5:
                    afficherCompetitions();
                    break;

                case 6:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        }while(choix != 6);

    }

    @Override
    public void menuResultat() {

        int choix;

        do{

            System.out.println("\n===== GESTION DES RESULTATS =====");
            System.out.println("1. Ajouter résultat");
            System.out.println("2. Modifier résultat");
            System.out.println("3. Supprimer résultat");
            System.out.println("4. Classement compétition");
            System.out.println("5. Afficher résultats");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix){

                case 1:
                    ajouterResultat();
                    break;

                case 2:
                    modifierResultat();
                    break;

                case 3:
                    supprimerResultat();
                    break;

                case 4:
                    classementCompetition();
                    break;

                case 5:
                    afficherResultats();
                    break;

                case 6:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        }while(choix != 6);

    }

    @Override
    public void menuStatistique() {

        int choix;

        do {

            System.out.println("\n===== STATISTIQUES =====");
            System.out.println("1. Afficher les statistiques");
            System.out.println("2. Tableau des médailles");
            System.out.println("3. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    statistiqueService.afficherStatistiques();
                    break;

                case 2:
                    statistiqueService.afficherTableauMedaille();
                    break;

                case 3:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 3);
    }



    private void ajouterUtilisateur(){

        scanner.nextLine();

        Utilisateur u = new Utilisateur();

        System.out.print("Nom complet : ");
        u.setNomComplet(scanner.nextLine());

        System.out.print("Login : ");
        u.setLogin(scanner.nextLine());

        System.out.print("Mot de passe : ");
        u.setMotDePasse(scanner.nextLine());

        System.out.print("Rôle : ");
        u.setRole(scanner.nextLine());

        utilisateurDAO.ajouterUtilisateur(u);
    }

    private void modifierUtilisateur(){

        scanner.nextLine();

        Utilisateur u = new Utilisateur();

        System.out.print("Id : ");
        u.setIdUtilisateur(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nom complet : ");
        u.setNomComplet(scanner.nextLine());

        System.out.print("Login : ");
        u.setLogin(scanner.nextLine());

        System.out.print("Mot de passe : ");
        u.setMotDePasse(scanner.nextLine());

        System.out.print("Rôle : ");
        u.setRole(scanner.nextLine());

        utilisateurDAO.modifierUtilisateur(u);
    }

    private void supprimerUtilisateur(){

        System.out.print("Id utilisateur : ");

        int id = scanner.nextInt();

        utilisateurDAO.supprimerUtilisateur(id);
    }

    private void rechercherUtilisateur(){

        System.out.print("Id utilisateur : ");

        int id = scanner.nextInt();

        Utilisateur u = utilisateurDAO.rechercherUtilisateur(id);

        if(u != null){

            System.out.println("Id : " + u.getIdUtilisateur());
            System.out.println("Nom : " + u.getNomComplet());
            System.out.println("Login : " + u.getLogin());
            System.out.println("Rôle : " + u.getRole());

        }else{

            System.out.println("Utilisateur introuvable.");
        }
    }

    private void afficherUtilisateurs(){

        List<Utilisateur> liste = utilisateurDAO.afficherUtilisateurs();

        for(Utilisateur u : liste){

            System.out.println("--------------------------");
            System.out.println("Id : " + u.getIdUtilisateur());
            System.out.println("Nom : " + u.getNomComplet());
            System.out.println("Login : " + u.getLogin());
            System.out.println("Rôle : " + u.getRole());
        }
    }

    private void ajouterPays(){

        scanner.nextLine();

        Pays p = new Pays();

        System.out.print("Nom du pays : ");
        p.setNomPays(scanner.nextLine());

        System.out.print("Continent : ");
        p.setContinent(scanner.nextLine());

        paysDAO.ajouterPays(p);

    }

    private void modifierPays(){

        scanner.nextLine();

        Pays p = new Pays();

        System.out.print("Id du pays : ");
        p.setIdPays(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nom du pays : ");
        p.setNomPays(scanner.nextLine());

        System.out.print("Continent : ");
        p.setContinent(scanner.nextLine());

        paysDAO.modifierPays(p);

    }

    private void supprimerPays(){

        System.out.print("Id du pays : ");

        int id = scanner.nextInt();

        paysDAO.supprimerPays(id);

    }

    private void rechercherPays(){

        System.out.print("Id du pays : ");

        int id = scanner.nextInt();

        Pays p = paysDAO.rechercherPays(id);

        if(p != null){

            System.out.println("----------------------");
            System.out.println("Id : " + p.getIdPays());
            System.out.println("Nom : " + p.getNomPays());
            System.out.println("Continent : " + p.getContinent());

        }else{

            System.out.println("Pays introuvable.");

        }

    }

    private void afficherPays(){

        List<Pays> liste = paysDAO.afficherPays();

        for(Pays p : liste){

            System.out.println("----------------------");
            System.out.println("Id : " + p.getIdPays());
            System.out.println("Nom : " + p.getNomPays());
            System.out.println("Continent : " + p.getContinent());

        }

    }

    private void ajouterDiscipline(){

        scanner.nextLine();

        Discipline d = new Discipline();

        System.out.print("Nom : ");
        d.setNomDiscipline(scanner.nextLine());

        System.out.print("Description : ");
        d.setDescription(scanner.nextLine());

        disciplineDAO.ajouterDiscipline(d);

    }

    private void modifierDiscipline(){

        scanner.nextLine();

        Discipline d = new Discipline();

        System.out.print("Id : ");
        d.setIdDiscipline(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nom : ");
        d.setNomDiscipline(scanner.nextLine());

        System.out.print("Description : ");
        d.setDescription(scanner.nextLine());

        disciplineDAO.modifierDiscipline(d);

    }

    private void supprimerDiscipline(){

        System.out.print("Id : ");

        disciplineDAO.supprimerDiscipline(scanner.nextInt());

    }

    private void rechercherDiscipline(){

        System.out.print("Id : ");

        Discipline d = disciplineDAO.rechercherDiscipline(scanner.nextInt());

        if(d!=null){

            System.out.println(d.getIdDiscipline());
            System.out.println(d.getNomDiscipline());
            System.out.println(d.getDescription());

        }

    }

    private void afficherDisciplines(){

        List<Discipline> liste = disciplineDAO.afficherDisciplines();

        for(Discipline d : liste){

            System.out.println("----------------");
            System.out.println(d.getIdDiscipline());
            System.out.println(d.getNomDiscipline());
            System.out.println(d.getDescription());

        }

    }

    private void ajouterCompetition(){

        scanner.nextLine();

        Competition c = new Competition();

        System.out.print("Nom compétition : ");
        c.setNomCompetition(scanner.nextLine());

        System.out.print("Date compétition (yyyy-mm-dd) : ");
        c.setDateCompetition(java.sql.Date.valueOf(scanner.nextLine()));

        System.out.println("Lieu :");
        System.out.println("1. Dakar");
        System.out.println("2. Diamniadio");
        System.out.println("3. Saly");
        System.out.print("Choix : ");

        int choixLieu = scanner.nextInt();

        switch (choixLieu) {

            case 1:
                c.setLieu("Dakar");
                break;

            case 2:
                c.setLieu("Diamniadio");
                break;

            case 3:
                c.setLieu("Saly");
                break;

            default:
                System.out.println("Lieu invalide.");
                return;
        }

        System.out.print("Id discipline : ");
        int idDiscipline = scanner.nextInt();

        Discipline d = new Discipline();
        d.setIdDiscipline(idDiscipline);

        c.setDiscipline(d);

        competitionDAO.ajouterCompetition(c);
    }

    private void modifierCompetition(){

        scanner.nextLine();

        Competition c = new Competition();

        System.out.print("Id compétition : ");
        c.setIdCompetition(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nom compétition : ");
        c.setNomCompetition(scanner.nextLine());

        System.out.print("Date compétition (yyyy-mm-dd) : ");
        c.setDateCompetition(java.sql.Date.valueOf(scanner.nextLine()));

        System.out.print("Lieu : ");
        c.setLieu(scanner.nextLine());

        System.out.print("Id discipline : ");
        Discipline d = new Discipline();
        d.setIdDiscipline(scanner.nextInt());

        c.setDiscipline(d);

        competitionDAO.modifierCompetition(c);
    }

    private void supprimerCompetition(){

        System.out.print("Id compétition : ");

        int id = scanner.nextInt();

        competitionDAO.supprimerCompetition(id);
    }

    private void rechercherCompetition(){

        System.out.print("Id compétition : ");

        int id = scanner.nextInt();

        Competition c = competitionDAO.rechercherCompetition(id);

        if(c != null){

            System.out.println("-------------------------");
            System.out.println("Id : " + c.getIdCompetition());
            System.out.println("Nom : " + c.getNomCompetition());
            System.out.println("Date : " + c.getDateCompetition());
            System.out.println("Lieu : " + c.getLieu());

        }else{

            System.out.println("Compétition introuvable.");
        }
    }

    private void afficherCompetitions(){

        List<Competition> liste = competitionDAO.afficherCompetitions();

        for(Competition c : liste){

            System.out.println("-------------------------");
            System.out.println("Id : " + c.getIdCompetition());
            System.out.println("Nom : " + c.getNomCompetition());
            System.out.println("Date : " + c.getDateCompetition());
            System.out.println("Lieu : " + c.getLieu());

        }
    }

    private void ajouterAthlete(){

        scanner.nextLine();

        Athlete a = new Athlete();

        System.out.print("Nom : ");
        a.setNom(scanner.nextLine());

        System.out.print("Prénom : ");
        a.setPrenom(scanner.nextLine());

        System.out.print("Sexe : ");
        a.setSexe(scanner.nextLine());

        System.out.print("Date de naissance (yyyy-mm-dd) : ");
        a.setDateNaissance(java.sql.Date.valueOf(scanner.nextLine()));

        System.out.print("Id pays : ");
        int idPays = scanner.nextInt();

        Pays p = new Pays();
        p.setIdPays(idPays);
        a.setPays(p);

        System.out.print("Id discipline : ");
        int idDiscipline = scanner.nextInt();

        Discipline d = new Discipline();
        d.setIdDiscipline(idDiscipline);
        a.setDiscipline(d);

        athleteDAO.ajouterAthlete(a);
    }

    private void modifierAthlete(){

        scanner.nextLine();

        Athlete a = new Athlete();

        System.out.print("Id athlète : ");
        a.setIdAthlete(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nom : ");
        a.setNom(scanner.nextLine());

        System.out.print("Prénom : ");
        a.setPrenom(scanner.nextLine());

        System.out.print("Sexe : ");
        a.setSexe(scanner.nextLine());

        System.out.print("Date de naissance (yyyy-mm-dd) : ");
        a.setDateNaissance(java.sql.Date.valueOf(scanner.nextLine()));

        System.out.print("Id pays : ");
        Pays p = new Pays();
        p.setIdPays(scanner.nextInt());
        a.setPays(p);

        System.out.print("Id discipline : ");
        Discipline d = new Discipline();
        d.setIdDiscipline(scanner.nextInt());
        a.setDiscipline(d);

        athleteDAO.modifierAthlete(a);
    }

    private void supprimerAthlete(){

        System.out.print("Id athlète : ");

        int id = scanner.nextInt();

        athleteDAO.supprimerAthlete(id);
    }

    private void rechercherAthlete(){

        System.out.print("Id athlète : ");

        int id = scanner.nextInt();

        Athlete a = athleteDAO.rechercherAthlete(id);

        if(a != null){

            System.out.println("-------------------------");
            System.out.println("Id : " + a.getIdAthlete());
            System.out.println("Nom : " + a.getNom());
            System.out.println("Prénom : " + a.getPrenom());
            System.out.println("Sexe : " + a.getSexe());
            System.out.println("Date naissance : " + a.getDateNaissance());

        }else{

            System.out.println("Athlète introuvable.");
        }
    }

    private void afficherAthletes(){

        List<Athlete> liste = athleteDAO.afficherAthletes();

        for(Athlete a : liste){

            System.out.println("-------------------------");
            System.out.println("Id : " + a.getIdAthlete());
            System.out.println("Nom : " + a.getNom());
            System.out.println("Prénom : " + a.getPrenom());
            System.out.println("Sexe : " + a.getSexe());
            System.out.println("Date naissance : " + a.getDateNaissance());

        }
    }

    private void ajouterResultat(){

        Resultat r = new Resultat();

        System.out.print("Id athlète : ");
        Athlete a = new Athlete();
        a.setIdAthlete(scanner.nextInt());
        r.setAthlete(a);

        System.out.print("Id compétition : ");
        Competition c = new Competition();
        c.setIdCompetition(scanner.nextInt());
        r.setCompetition(c);

        System.out.print("Score : ");
        r.setScore(scanner.nextDouble());

        System.out.print("Rang : ");
        r.setRang(scanner.nextInt());

        resultatDAO.ajouterResultat(r);
    }

    private void modifierResultat(){

        Resultat r = new Resultat();

        System.out.print("Id résultat : ");
        r.setIdResultat(scanner.nextInt());

        System.out.print("Id athlète : ");
        Athlete a = new Athlete();
        a.setIdAthlete(scanner.nextInt());
        r.setAthlete(a);

        System.out.print("Id compétition : ");
        Competition c = new Competition();
        c.setIdCompetition(scanner.nextInt());
        r.setCompetition(c);

        System.out.print("Score : ");
        r.setScore(scanner.nextDouble());

        System.out.print("Rang : ");
        r.setRang(scanner.nextInt());

        resultatDAO.modifierResultat(r);
    }

    private void supprimerResultat(){

        System.out.print("Id résultat : ");

        int id = scanner.nextInt();

        resultatDAO.supprimerResultat(id);
    }

    private void rechercherResultat(){

        System.out.print("Id résultat : ");

        int id = scanner.nextInt();

        Resultat r = resultatDAO.rechercherResultat(id);

        if(r != null){

            System.out.println("-------------------------");
            System.out.println("Id : " + r.getIdResultat());
            System.out.println("Score : " + r.getScore());
            System.out.println("Rang : " + r.getRang());

        }else{

            System.out.println("Résultat introuvable.");
        }
    }

    private void afficherResultats(){

        List<Resultat> liste = resultatDAO.afficherResultats();

        for(Resultat r : liste){

            System.out.println("-------------------------");
            System.out.println("Id : " + r.getIdResultat());
            System.out.println("Score : " + r.getScore());
            System.out.println("Rang : " + r.getRang());

        }
    }

    private void classementCompetition(){

        System.out.print("Id compétition : ");

        int idCompetition = scanner.nextInt();

        List<Resultat> classement =
                resultatDAO.classementCompetition(idCompetition);

        if(classement.isEmpty()){

            System.out.println("Aucun résultat pour cette compétition.");

        }else{

            System.out.println("\n===== CLASSEMENT =====");

            for(Resultat r : classement){

                System.out.println(
                        "Rang : " + r.getRang()
                                + " | Athlète : "
                                + r.getAthlete().getNom()
                                + " "
                                + r.getAthlete().getPrenom()
                                + " | Score : "
                                + r.getScore()
                );
            }
        }
    }
}
