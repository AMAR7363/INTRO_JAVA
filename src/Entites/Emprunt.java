package Entites;

import java.util.Date;

public class Emprunt {
    private Date dateEmprunt;
    private Livre livre;
    private Lecteur lecteur;
    private Integer delai;
    private Integer nbliverP;

    public Emprunt(int i, String pagneNiur, String amarZouboye, int delai, int nbliverP) {
    }

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(Date dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public Livre getLivre() {
        return livre;
    }

    public void setLivre(Livre livre) {
        this.livre = livre;
    }

    public Lecteur getLecteur() {
        return lecteur;
    }

    public void setLecteur(Lecteur lecteur) {
        this.lecteur = lecteur;
    }

    public Integer getDelai() {
        return delai;
    }

    public void setDelai(Integer delai) {
        this.delai = delai;
    }

    public Integer getNbliverP() {
        return nbliverP;
    }

    public void setNbliverP(Integer nbliverP) {
        this.nbliverP = nbliverP;
    }

    public Emprunt(Date dateEmprunt, Livre livre, Lecteur lecteur, Integer delai, Integer nbliverP) {
        this.dateEmprunt = dateEmprunt;
        this.livre = livre;
        this.lecteur = lecteur;
        this.delai = delai;
        this.nbliverP = nbliverP;

    }

    @Override
    public String toString() {
        String s = "Emprunt{" +
                "dateEmprunt=" + dateEmprunt +
                ", livre=" + livre +
                ", lecteur=" + lecteur +
                ", delai=" + delai +
                ", nbliverP=" + nbliverP +
                '}';
        return s;
    }
}
