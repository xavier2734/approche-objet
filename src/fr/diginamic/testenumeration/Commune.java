package fr.diginamic.testenumeration;

/**
 * Classe représentant une commune avec son nom, son nombre d'habitants
 * et le continent où elle se trouve.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Commune {

    /** Nom de la commune. */
    private String nom;

    /** Nombre d'habitants de la commune. */
    private int habitants;

    /** Continent où se trouve la commune. */
    private Continent continent;

    /**
     * Construit une commune avec toutes ses informations.
     *
     * @param nom       Le nom de la commune.
     * @param habitants Le nombre d'habitants.
     * @param continent Le continent où se trouve la commune.
     */
    public Commune(String nom, int habitants, Continent continent) {
        this.nom = nom;
        this.habitants = habitants;
        this.continent = continent;
    }

    /**
     * Retourne le nom de la commune.
     *
     * @return Le nom de la commune.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le nombre d'habitants de la commune.
     *
     * @return Le nombre d'habitants.
     */
    public int getHabitants() {
        return habitants;
    }

    /**
     * Retourne le continent où se trouve la commune.
     *
     * @return Le continent de la commune.
     */
    public Continent getContinent() {
        return continent;
    }

    /**
     * Modifie le continent de la commune.
     *
     * @param continent Le nouveau continent de la commune.
     */
    public void setContinent(Continent continent) {
        this.continent = continent;
    }

    /**
     * Retourne une représentation textuelle de la commune :
     * nom, nombre d'habitants et libellé du continent.
     *
     * @return Le détail de la commune sous forme de texte.
     */
    @Override
    public String toString() {

        return nom + " - "
                + habitants + " habitants - "
                + continent.getLibelle();
    }


}
