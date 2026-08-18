package service;

import dao.AthleteDAO;
public class IAthleteServiceImple implements IAthleteService{
    private AthleteDAO athleteDAO;

    public IAthleteServiceImple() {
        athleteDAO = new AthleteDAO();
    }

    @Override
    public void ajouterAthlete() {

    }

    @Override
    public void modifierAthlete() {

    }

    @Override
    public void supprimerAthlete() {

    }

    @Override
    public void rechercherAthlete() {

    }

    @Override
    public void afficherAthletes() {

    }
}
