package exo1;

public class NombreNegatifException extends Exception {
    private int valeurErronee;

    public NombreNegatifException(int valeur) {
        super("Erreur : Valeur négative non autorisée.");
        this.valeurErronee = valeur;
    }

    public int getValeurErronee() {
        return valeurErronee;
    }
}
