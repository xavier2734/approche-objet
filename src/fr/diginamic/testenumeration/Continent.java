package fr.diginamic.testenumeration;

/**
 * Énumération des continents, chacun avec un libellé destiné à l'affichage.
 *
 * @author xavier2734
 * @version 1.0
 */
public enum Continent {

    /** L'Europe. */
    EUROPE("Europe"),
    /** L'Afrique. */
    AFRIQUE("Afrique"),
    /** L'Asie. */
    ASIE("Asie"),
    /** L'Amérique. */
    AMERIQUE("Amérique"),
    /** L'Océanie. */
    OCEANIE("Océanie");

    /** Libellé du continent. */
    private String libelle;

    /**
     * Construit un continent avec son libellé.
     *
     * @param libelle Le libellé du continent.
     */
    Continent(String libelle) {
        this.libelle = libelle;
    }

    /**
     * Retourne le libellé du continent.
     *
     * @return Le libellé du continent.
     */
    public String getLibelle() {
        return libelle;
    }

}
