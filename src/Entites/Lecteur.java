package Entites;

public class Lecteur {
    private String Nom;
    private String Prenom;
    private String Adresse;
    private Integer Age;

    public Lecteur() {
    }

    public Lecteur(String nom, String prenom, String adresse, Integer age) {
        Nom = nom;
        Prenom = prenom;
        Adresse = adresse;
        Age = age;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public String getPrenom() {
        return Prenom;
    }

    public void setPrenom(String prenom) {
        Prenom = prenom;
    }

    public String getAdresse() {
        return Adresse;
    }

    public void setAdresse(String adresse) {
        Adresse = adresse;
    }

    public Integer getAge() {
        return Age;
    }

    public void setAge(Integer age) {
        Age = age;
    }

    @Override
    public String toString() {
      String s=  "Lecteur{" +
                "Nom='" + Nom + '\'' +
                ", Prenom='" + Prenom + '\'' +
                ", Adresse='" + Adresse + '\'' +
                ", Age=" + Age +
                '}';
      System.out.println(s);
      return s;
    }

}
