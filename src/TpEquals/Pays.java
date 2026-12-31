package TpEquals;

import java.util.Objects;

/**
 * Classe représentant un pays avec son nom et sa population.
 * Elle redéfinit la méthode equals() pour comparer deux pays
 * selon leurs données.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Pays {

    // Attributs privés pour respecter le principe d'encapsulation
    private String nom;        // Stocke le nom textuel du pays
    private int population;    // Stocke le nombre total d'habitants

    /**
     * Constructeur de la classe Pays
     * Permet d'initialiser les attributs de l'objet au moment de sa création avec 'new'
     *
     * @param nom        Le nom du pays.
     * @param population Le nombre total d'habitants.
     */
    public Pays(String nom, int population) {
        this.nom = nom;
        this.population = population;
    }

    // ==========================================================================
    // GETTERS ET SETTERS (Accesseurs et Mutateurs pour les attributs privés)
    // ==========================================================================

    /**
     * Retourne le nom du pays.
     *
     * @return Le nom du pays.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifie le nom du pays.
     *
     * @param nom Le nouveau nom du pays.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Retourne la population du pays.
     *
     * @return Le nombre total d'habitants.
     */
    public int getPopulation() {
        return population;
    }

    /**
     * Modifie la population du pays.
     *
     * @param population Le nouveau nombre d'habitants.
     */
    public void setPopulation(int population) {
        this.population = population;
    }

    // ==========================================================================
    // REDÉFINITION DE LA MÉTHODE EQUALS
    // ==========================================================================
    /**
     * Compare ce pays à un autre objet. Deux pays sont égaux
     * s'ils ont le même nom et la même population.
     *
     * @param obj L'objet à comparer.
     * @return true si les deux pays sont égaux, false sinon.
     */
    @Override
    public boolean equals(Object obj) {

        // ÉTAPE 1 : Comparaison des références mémoires (Réflexivité)
        // Si les deux variables pointent vers la même adresse, ils sont strictement identiques.
        if (this == obj) {
            return true;
        }

        // ÉTAPE 2 : Vérification de la validité et du type d'objet
        // Si l'objet à comparer n'existe pas (null) OU s'il provient d'une autre classe, l'égalité est impossible.
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        // ÉTAPE 3 : Le "Cast" (Conversion de type)
        // À ce stade, on sait que 'obj' est un Pays. On le convertit pour pouvoir lire ses variables internes.
        Pays autre = (Pays) obj;

        // ÉTAPE 4 : Comparaison sémantique des données métier
        // L'égalité est validée si et seulement si les populations ET les noms sont strictement identiques.
        return population == autre.population && Objects.equals(nom, autre.nom);
    }
}
