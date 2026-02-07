package exo1;

public class TestEntier {
    public static void main(String[] args) {
        try {
            EntierNaturel n = new EntierNaturel(5);
            System.out.println("Valeur initiale : " + n.getVal());
            
            n.setVal(2);
            n.decrementer();
            n.decrementer();
            System.out.println("Valeur après décrémentations : " + n.getVal());
            
            // Ce code va lever une exception
            n.decrementer(); 
            
        } catch (NombreNegatifException e) {
            System.err.println(e.getMessage());
            System.err.println("Valeur ayant causé l'erreur : " + e.getValeurErronee());
        }
    }
}
