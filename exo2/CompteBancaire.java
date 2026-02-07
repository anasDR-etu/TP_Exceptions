package exo2;


import java.util.ArrayList;

abstract class CompteBancaire {
    protected String numeroCompte;
    protected double solde;
    protected String nomTitulaire;

    public CompteBancaire(String numero, double soldeInitial, String titulaire) {
        this.numeroCompte = numero;
        this.solde = soldeInitial;
        this.nomTitulaire = titulaire;
    }

    public void deposer(double montant) {
        solde += montant;
        System.out.println("Dépôt de " + montant + " effectué. Nouveau solde : " + solde);
    }

    public abstract void retirer(double montant) throws FondsInsuffisantsException;

    public void transferer(double montant, CompteBancaire destination) 
            throws FondsInsuffisantsException, CompteInexistantException {
        if (destination == null) throw new CompteInexistantException("Compte destinataire introuvable.");
        this.retirer(montant);
        destination.deposer(montant);
        System.out.println("Transfert de " + montant + " vers " + destination.numeroCompte + " réussi.");
    }

    public void afficherSolde() {
        System.out.println("Compte " + numeroCompte + " (" + nomTitulaire + ") | Solde : " + solde);
    }
}

class CompteCourant extends CompteBancaire {
    private double decouvertAutorise;

    public CompteCourant(String num, double solde, String nom, double decouvert) {
        super(num, solde, nom);
        this.decouvertAutorise = decouvert;
    }

    @Override
    public void retirer(double montant) throws FondsInsuffisantsException {
        if (solde + decouvertAutorise < montant) 
            throw new FondsInsuffisantsException("Découvert dépassé sur le compte " + numeroCompte);
        solde -= montant;
    }
}

class CompteEpargne extends CompteBancaire {
    private double tauxInteret = 0.02; // 2%

    public CompteEpargne(String num, double solde, String nom) {
        super(num, solde, nom);
    }

    public void genererInterets() {
        solde += solde * tauxInteret;
    }

    @Override
    public void retirer(double montant) throws FondsInsuffisantsException {
        if (solde < montant) throw new FondsInsuffisantsException("Solde insuffisant (Epargne).");
        solde -= montant;
    }
}
