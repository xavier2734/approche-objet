package fr.diginamic.Operations.entites1;

/**
 * Classe représentant un salarié avec son nom, son prénom et son salaire.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Salarie {

    /** Nom du salarié. */
    private String nom;

    /** Prénom du salarié. */
    private String prenom;

    /** Salaire du salarié. */
    private double salaire;

    /**
     * Construit un salarié avec toutes ses informations.
     *
     * @param nom     Le nom du salarié.
     * @param prenom  Le prénom du salarié.
     * @param salaire Le salaire du salarié.
     */
    public Salarie(String nom, String prenom, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
    }

    /**
     * Retourne le nom du salarié.
     *
     * @return Le nom du salarié.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom du salarié.
     *
     * @return Le prénom du salarié.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Retourne le salaire du salarié.
     *
     * @return Le salaire du salarié.
     */
    public double getSalaire() {
        return salaire;


    }
}
