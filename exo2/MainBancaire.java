package exo2;
import java.util.ArrayList;

public class MainBancaire {
    public static void main(String[] args) {
        ArrayList<CompteBancaire> banque = new ArrayList<>();

        // 1. Ajouter des comptes
        banque.add(new CompteCourant("C1", 1000, "ANAS", 500));
        banque.add(new CompteEpargne("E1", 5000, "HAMZA"));

        try {
            // 2. Opérations
            CompteBancaire alice = banque.get(0);
            CompteBancaire bob = banque.get(1);

            alice.retirer(1200); // OK car découvert de 500
            alice.afficherSolde();

            bob.transferer(6000, alice); // Devrait lever FondsInsuffisantsException

        } catch (FondsInsuffisantsException | CompteInexistantException e) {
            System.err.println("ERREUR : " + e.getMessage());
        } finally {
            System.out.println("Fin des opérations bancaires.");
        }
    }
}
