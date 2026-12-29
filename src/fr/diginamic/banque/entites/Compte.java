package fr.diginamic.banque.entites;

/**
 * Classe représentant un compte bancaire, identifié par un numéro
 * et possédant un solde.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Compte {

    // Attributs
    /** Numéro du compte. */
    private String numeroCompte;   // Attributs privés (encapsulation)

    /** Solde du compte. */
    private double solde;

    // Constructeur
    /**
     * Construit un compte avec son numéro et son solde de départ.
     *
     * @param numeroCompte Le numéro du compte.
     * @param solde        Le solde de départ du compte.
     */
        public Compte(String numeroCompte, double solde) { // double : type primitif (aussi appelé type atomique)
        this.numeroCompte = numeroCompte;
        this.solde = solde;

    }

    /**
     * Retourne une représentation textuelle du compte : numéro et solde.
     *
     * @return Le détail du compte sous forme de texte.
     */
    @Override
    public String toString() {
        return "Compte{" +
                "numeroCompte='" + numeroCompte + '\'' +
                ", solde=" + solde +
                '}';
    }

    /**
     * Retourne le numéro du compte.
     *
     * @return Le numéro du compte.
     */
    public String getNumeroCompte() {
        return numeroCompte;
    }

    /**
     * Retourne le solde du compte.
     *
     * @return Le solde du compte.
     */
    public double getSolde() {
        return solde;
    }
}
