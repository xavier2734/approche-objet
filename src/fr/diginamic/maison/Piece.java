package fr.diginamic.maison;

/**
 * Classe abstraite représentant une pièce d'une maison, avec une superficie
 * et un étage. Elle sert de classe mère à Chambre, Cuisine, SalleDeBain,
 * Salon et WC.
 *
 * @author xavier2734
 * @version 1.0
 */
public abstract class Piece {

    /** Superficie de la pièce. */
    protected double superficie;

    /** Étage où se trouve la pièce. */
    protected int etage;

    /**
     * Initialise la superficie et l'étage de la pièce.
     * Ce constructeur est appelé par les classes filles avec super().
     *
     * @param superficie La superficie de la pièce.
     * @param etage      L'étage où se trouve la pièce.
     */
    public Piece(double superficie, int etage) {
        this.superficie = superficie;
        this.etage = etage;
    }

    /**
     * Retourne la superficie de la pièce.
     *
     * @return La superficie de la pièce.
     */
    public double getSuperficie() {
        return superficie;
    }

    /**
     * Retourne l'étage où se trouve la pièce.
     *
     * @return L'étage de la pièce.
     */
    public int getEtage() {
        return etage;
    }
}


// Classe mère (parent)
