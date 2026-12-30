package fr.diginamic.testenumeration;

/**
 * Énumération des saisons, chacune avec un nom et un numéro d'ordre.
 *
 * @author xavier2734
 * @version 1.0
 */
public enum Saison {

    /** Le printemps, saison numéro 1. */
    PRINTEMPS("Printemps",1),
    /** L'été, saison numéro 2. */
    ETE("Ete",2),
    /** L'automne, saison numéro 3. */
    AUTOMNE("Automne",3),
    /** L'hiver, saison numéro 4. */
    HIVER("Hiver",4);

    /** Nom de la saison. */
    private String nom;

    /** Numéro d'ordre de la saison. */
    private int numero;

    /**
     * Construit une saison avec son nom et son numéro d'ordre.
     *
     * @param nom    Le nom de la saison.
     * @param numero Le numéro d'ordre de la saison.
     */
    private Saison(String nom, int numero) {
        this.nom = nom;
        this.numero = numero;
    }

    /**
     * Retourne le numéro d'ordre de la saison.
     *
     * @return Le numéro de la saison.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Recherche une saison à partir de son numéro d'ordre.
     *
     * @param numero Le numéro de la saison recherchée.
     * @return La saison trouvée, ou null si aucun numéro ne correspond.
     */
    public static Saison getSaisonParNumero(int numero) {

        // On parcourt toutes les saisons jusqu'à trouver le bon numéro
        for (Saison saison : Saison.values()) {
            if (saison.numero == numero) {
                return saison;
            }
        }
        // Aucune saison trouvée
        return null;
    }

    /**
     * Retourne le nom de la saison.
     *
     * @return Le nom de la saison.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne une représentation textuelle de la saison : nom et numéro.
     *
     * @return Le détail de la saison sous forme de texte.
     */
    @Override
    public String toString() {
        return "Saison{" +
                "nom='" + nom + '\'' +
                ", numero=" + numero +
                '}';
    }
}
