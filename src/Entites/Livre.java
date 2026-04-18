package Entites;

public class Livre {
    private String Titre;
    private String Auteur;
    private String Isbn;

    public Livre() {
    }

    public Livre(String titre, String auteur, String isbn) {
        Titre = titre;
        Auteur = auteur;
        Isbn = isbn;
    }

    public String getTitre() {
        return Titre;
    }

    public void setTitre(String titre) {
        Titre = titre;
    }

    public String getAuteur() {
        return Auteur;
    }

    public void setAuteur(String auteur) {
        Auteur = auteur;
    }

    public String getIsbn() {
        return Isbn;
    }

    public void setIsbn(String isbn) {
        Isbn = isbn;
    }

    @Override
    public String toString() {
        String s= "Livre{" +
                "Titre='" + Titre + '\'' +
                ", Auteur='" + Auteur + '\'' +
                ", Isbn='" + Isbn + '\'' +
                '}';
        return s;
    }
}
