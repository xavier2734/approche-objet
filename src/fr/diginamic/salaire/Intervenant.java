package fr.diginamic.salaire;

/**
 * Classe abstraite représentant un intervenant, avec un nom et un prénom.
 * Elle sert de classe mère à Salarie et Pigiste.
 *
 * @author xavier2734
 * @version 1.0
 */
public abstract class Intervenant { 

    // Informations communes à tous les intervenants
    /** Nom de l'intervenant. */
    private String nom;

    /** Prénom de l'intervenant. */
    private String prenom;

    // Constructeur de la classe mère
    /**
     * Initialise le nom et le prénom de l'intervenant.
     * Ce constructeur est appelé par les classes filles avec super().
     *
     * @param nom    Le nom de l'intervenant.
     * @param prenom Le prénom de l'intervenant.
     */
    public Intervenant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    // Chaque classe fille calculera son salaire à sa manière
    /**
     * Retourne le salaire de l'intervenant.
     *
     * @return Le salaire de l'intervenant.
     */
    public abstract double getSalaire();

    // Chaque classe fille retournera son statut
    /**
     * Retourne le statut de l'intervenant.
     *
     * @return Le statut de l'intervenant.
     */
    public abstract String getStatut();

    // Affiche toutes les informations d'un intervenant
    /**
     * Affiche dans la console le nom, le prénom, le salaire
     * et le statut de l'intervenant.
     */
    public void afficherDonnees() {

        System.out.println("--------------------------");
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);

        // Appel de la méthode de la classe fille
        System.out.println("Salaire : " + getSalaire() + " €");

        // Appel de la méthode de la classe fille
        System.out.println("Statut : " + getStatut());

        System.out.println("--------------------------");
    }

    /**
     * Retourne le nom de l'intervenant.
     *
     * @return Le nom de l'intervenant.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom de l'intervenant.
     *
     * @return Le prénom de l'intervenant.
     */
    public String getPrenom() {
        return prenom;
    }
}
