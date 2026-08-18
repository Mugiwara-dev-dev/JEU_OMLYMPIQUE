package model;

import java.sql.Date;

public class Competition {

    private int idCompetition;
    private String nomCompetition;
    private Date dateCompetition;
    private String lieu;
    private Discipline discipline;

    public Competition() {
    }

    public Competition(int idCompetition, String nomCompetition,
                       Date dateCompetition, String lieu,
                       Discipline discipline) {
        this.idCompetition = idCompetition;
        this.nomCompetition = nomCompetition;
        this.dateCompetition = dateCompetition;
        this.lieu = lieu;
        this.discipline = discipline;
    }

    public int getIdCompetition() {
        return idCompetition;
    }

    public void setIdCompetition(int idCompetition) {
        this.idCompetition = idCompetition;
    }

    public String getNomCompetition() {
        return nomCompetition;
    }

    public void setNomCompetition(String nomCompetition) {
        this.nomCompetition = nomCompetition;
    }

    public Date getDateCompetition() {
        return dateCompetition;
    }

    public void setDateCompetition(Date dateCompetition) {
        this.dateCompetition = dateCompetition;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public void setDiscipline(Discipline discipline) {
        this.discipline = discipline;
    }

    @Override
    public String toString() {
        return "Competition{" +
                "idCompetition=" + idCompetition +
                ", nomCompetition='" + nomCompetition + '\'' +
                ", dateCompetition=" + dateCompetition +
                ", lieu='" + lieu + '\'' +
                ", discipline=" + discipline.getNomDiscipline() +
                '}';
    }
}
