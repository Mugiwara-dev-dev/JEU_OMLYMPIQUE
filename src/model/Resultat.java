package model;

public class Resultat {

    private int idResultat;
    private Athlete athlete;
    private Competition competition;
    private double score;
    private int rang;

    public Resultat() {
    }

    public Resultat(int idResultat, Athlete athlete,
                    Competition competition,
                    double score, int rang) {
        this.idResultat = idResultat;
        this.athlete = athlete;
        this.competition = competition;
        this.score = score;
        this.rang = rang;
    }

    public int getIdResultat() {
        return idResultat;
    }

    public void setIdResultat(int idResultat) {
        this.idResultat = idResultat;
    }

    public Athlete getAthlete() {
        return athlete;
    }

    public void setAthlete(Athlete athlete) {
        this.athlete = athlete;
    }

    public Competition getCompetition() {
        return competition;
    }

    public void setCompetition(Competition competition) {
        this.competition = competition;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getRang() {
        return rang;
    }

    public void setRang(int rang) {
        this.rang = rang;
    }

    @Override
    public String toString() {
        return "Resultat{" +
                "idResultat=" + idResultat +
                ", athlete=" + athlete.getNom() +
                ", competition=" + competition.getNomCompetition() +
                ", score=" + score +
                ", rang=" + rang +
                '}';
    }
}
