package fr.diginamic.entreprise;

/**
 * Classe représentant un employé avec son nom, son prénom et son salaire.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Employe {

    /** Nom de l'employé. */
    private String nom;

    /** Prénom de l'employé. */
    private String prenom;

    /** Salaire de l'employé. */
    private double salaire;

    /**
     * Construit un employé avec toutes ses informations.
     *
     * @param nom     Le nom de l'employé.
     * @param prenom  Le prénom de l'employé.
     * @param salaire Le salaire de l'employé.
     */
    public Employe(String nom, String prenom, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
    }

    /**
     * Retourne le nom de l'employé.
     *
     * @return Le nom de l'employé.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom de l'employé.
     *
     * @return Le prénom de l'employé.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Retourne le salaire de l'employé.
     *
     * @return Le salaire de l'employé.
     */
    public double getSalaire() {
        return salaire;
    }

    /**
     * Modifie le nom de l'employé.
     *
     * @param nom Le nouveau nom de l'employé.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Modifie le prénom de l'employé.
     *
     * @param prenom Le nouveau prénom de l'employé.
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Modifie le salaire de l'employé.
     *
     * @param salaire Le nouveau salaire de l'employé.
     */
    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    /**
     * Retourne une représentation textuelle de l'employé :
     * nom, prénom et salaire.
     *
     * @return Le détail de l'employé sous forme de texte.
     */
    @Override
    public String toString() {
        return "employe{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", salaire='" + salaire + '\'' +
                '}';
    }
}
