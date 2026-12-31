package fr.diginamic.zoo;

import java.util.Objects; // Import utile pour comparer proprement des objets (évite les NullPointerException)

/**
 * Classe représentant un animal du zoo avec son nom, sa famille, son espèce,
 * son poids et son alimentation.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Animal {  // Classe qui représente un animal dans le zoo, c'est le "plan" à partir duquel on crée des animaux (new Animal(...))

    /** Nom de l'animal. */
    private String nom;

    /** Famille de l'animal (Lion, Girafe...). */
    private String famille;

    /** Espèce de l'animal (Mammifere, Reptile, Poisson ou Oiseau). */
    private String espece;

    /** Poids de l'animal en kg. */
    private double poids;

    /** Alimentation de l'animal (Herbivore, Carnivore ou Omnivore). */
    private String alimentation;

    /**
     * Construit un animal avec toutes ses informations.
     *
     * @param nom          Le nom de l'animal.
     * @param famille      La famille de l'animal.
     * @param espece       L'espèce de l'animal.
     * @param poids        Le poids de l'animal en kg.
     * @param alimentation L'alimentation de l'animal.
     */
    public Animal(String nom, String famille, String espece, double poids, String alimentation) {  // Constructeur : permet de créer un animal
                                                                                                   // avec toutes ses infos
        this.nom = nom;
        this.famille = famille;
        this.espece = espece;
        this.poids = poids;
        this.alimentation = alimentation;
    }
    // GETTERS Permettent de lire les valeurs (car les attributs sont private)
    // SETTERS Permettent de modifier les valeurs si besoin
    /**
     * Retourne le nom de l'animal.
     *
     * @return Le nom de l'animal.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifie le nom de l'animal.
     *
     * @param nom Le nouveau nom de l'animal.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Retourne la famille de l'animal.
     *
     * @return La famille de l'animal.
     */
    public String getFamille() {
        return famille;
    }

    /**
     * Modifie la famille de l'animal.
     *
     * @param famille La nouvelle famille de l'animal.
     */
    public void setFamille(String famille) {
        this.famille = famille;
    }

    /**
     * Retourne l'espèce de l'animal.
     *
     * @return L'espèce de l'animal.
     */
    public String getEspece() {
        return espece;
    }

    /**
     * Modifie l'espèce de l'animal.
     *
     * @param espece La nouvelle espèce de l'animal.
     */
    public void setEspece(String espece) {
        this.espece = espece;
    }

    /**
     * Retourne le poids de l'animal.
     *
     * @return Le poids de l'animal en kg.
     */
    public double getPoids() {
        return poids;
    }

    /**
     * Modifie le poids de l'animal.
     *
     * @param poids Le nouveau poids de l'animal en kg.
     */
    public void setPoids(double poids) {
        this.poids = poids;
    }

    /**
     * Retourne l'alimentation de l'animal.
     *
     * @return L'alimentation de l'animal.
     */
    public String getAlimentation() {
        return alimentation;
    }

    /**
     * Modifie l'alimentation de l'animal.
     *
     * @param alimentation La nouvelle alimentation de l'animal.
     */
    public void setAlimentation(String alimentation) {
        this.alimentation = alimentation;
    }

    // equals() Sert à comparer deux animaux (utile pour les collections)
    /**
     * Compare cet animal à un autre objet. Deux animaux sont égaux
     * si toutes leurs informations sont identiques.
     *
     * @param o L'objet à comparer.
     * @return true si les deux animaux sont égaux, false sinon.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Animal animal)) return false;
        return Double.compare(poids, animal.poids) == 0 && Objects.equals(nom, animal.nom) && Objects.equals(famille, animal.famille) && Objects.equals(espece, animal.espece) && Objects.equals(alimentation, animal.alimentation);
    }

    // hashCode() Doit toujours aller avec equals()
    /**
     * Calcule le code de hachage de l'animal à partir de toutes
     * ses informations.
     *
     * @return Le code de hachage de l'animal.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nom, famille, espece, poids, alimentation);
    }

    // toString() Permet d'afficher l'objet proprement
    /**
     * Retourne une représentation textuelle de l'animal
     * avec toutes ses informations.
     *
     * @return Le détail de l'animal sous forme de texte.
     */
    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom + '\'' +
                ", famille='" + famille + '\'' +
                ", espece='" + espece + '\'' +
                ", poids=" + poids +
                ", alimentation='" + alimentation + '\'' +
                '}';
    }
}
