package Principale;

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

        System.out.println(l2);
        System.out.println(l3);
        System.out.println(l4);
        System.out.println(l5);
        System.out.println(l6);
        System.out.println(l7);
        System.out.println(l8);
        System.out.println(l9);
        System.out.println(l10);


        }
}