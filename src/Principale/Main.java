package Principale;

import Entites.Emprunt;
import Entites.Lecteur;
import Entites.Livre;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Livre l1= new Livre();
        Livre l2= new Livre("pagne noir", "kadi", "1");
        Livre l3= new Livre("wagrin", "Amadou Aptb", "3");
        Livre l4= new Livre("Enfant noir", "Camara lay", "4");
        Livre l5= new Livre("Sous l'orage", "Sydou Bt", "5");
        Livre l6= new Livre("mon baux village", "mahamadou", "6");
        Livre l7= new Livre("Ma mère", "fatoumata", "7");
        Livre l8= new Livre("Le Mariage", "BaBa", "8");
        Livre l9= new Livre("Ma Patrie", "Seydou BK","9");
        Livre l10= new Livre("la vie", "Amar", "10");

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        System.out.println(l4);
        System.out.println(l5);
        System.out.println(l6);
        System.out.println(l7);
        System.out.println(l8);
        System.out.println(l9);
        System.out.println(l10);


        Lecteur L1= new Lecteur();
        Lecteur L2=new Lecteur("Amar", "Zouboye", "DMK73", 22);
        Lecteur L3=new Lecteur("Mariam", "Zouboye", "DMK73", 33);
        Lecteur L4=new Lecteur("Tom", "traore", "DMK73", 44);
        Lecteur L5=new Lecteur("coumba", "kane", "DMK73", 55);
        Lecteur L6=new Lecteur("boureima", "Kanné", "DMK73", 66);
        Lecteur L7=new Lecteur("oumar", "Diarra", "DMK73", 77);
        Lecteur L8=new Lecteur("adou", "Zouboye", "DMK73", 88);
        Lecteur L9=new Lecteur("Pah", "Zouboye", "DMK73", 99);
        Lecteur L10=new Lecteur("fatoumata", "Diallo", "DMK73", 47);

        System.out.println(L1);
        System.out.println(L2);
        System.out.println(L3);
        System.out.println(L4);
        System.out.println(L5);
        System.out.println(L6);
        System.out.println(L7);
        System.out.println(L8);
        System.out.println(L9);
        System.out.println(L10);

        Emprunt e1= new Emprunt(10 / 18 / 2008, "pagne niur", "Amar Zouboye", 10, 2);
        Emprunt e2= new Emprunt(10/18/2008, "page noir", "Amar Zouboye", 10, 2);
        System.out.println(e2);
        System.out.println(e1);
    }
}