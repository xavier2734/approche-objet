package fr.diginamic.banque.entites;

/**
 * Classe représentant un compte bancaire rémunéré. Elle hérite de Compte
 * et y ajoute un taux de rémunération.
 *
 * @author xavier2734
 * @version 1.0
 */
public class CompteTaux extends Compte {

    /** Taux de rémunération du compte. */
    private double tauxRemuneration;

    /**
     * Construit un compte rémunéré avec son numéro, son solde de départ
     * et son taux de rémunération.
     *
     * @param numeroCompte     Le numéro du compte.
     * @param solde            Le solde de départ du compte.
     * @param tauxRemuneration Le taux de rémunération du compte.
     */
    public CompteTaux(String numeroCompte, double solde, double tauxRemuneration) {  // hérite de Compte et va représenter le concept de compte rémunéré
        super(numeroCompte, solde);   // Appel du constructeur de la classe mère Compte
        this.tauxRemuneration = tauxRemuneration;  // Taux de rémunération
    }

    /**
     * Retourne le taux de rémunération du compte.
     *
     * @return Le taux de rémunération.
     */
    public double getTauxRemuneration() {
        return tauxRemuneration;
    }

    /**
     * Retourne une représentation textuelle du compte rémunéré :
     * numéro, solde et taux de rémunération.
     *
     * @return Le détail du compte rémunéré sous forme de texte.
     */
    @Override
    public String toString() {  // super pour appeler la méthode toString() de Compte
// Récupère l'affichage de Compte puis ajoute le taux
        return super.toString() +
                ", tauxRemuneration=" + tauxRemuneration;  //  Ajout du tauxRemuneration
    }
}

/*Héritage vs association : public class Voiture {
    private String marque;
    private String modele;
    private String categorie;
    private Moteur moteur; //association - la voiture a un moteur
} et classe Moteur : public class Moteur {
    private String puissance;
    private double cylindree;
}  ==> Exemple d'héritage et association*/
