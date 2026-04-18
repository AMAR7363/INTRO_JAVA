import Entites.Livre;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Livre l1=new Livre();
        Livre l2= new Livre("pagne noir", "Kadi",'1' );
        Livre l2= new Livre("wagrin", "Amadou Atb", '2');
        Livre l3= new Livre("enfant noir", "Camara lay", '3');
        Livre l4= new Livre("sous l'orage", "Seydou BT", '4');
        Livre l5= new Livre("Le petit prince", "Amed"'5');

    }
}