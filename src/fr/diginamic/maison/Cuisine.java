package fr.diginamic.maison;

/**
 * Classe représentant une cuisine. Elle hérite de Piece.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Cuisine extends Piece {

    /**
     * Construit une cuisine avec sa superficie et son étage.
     *
     * @param superficie La superficie de la cuisine.
     * @param etage      L'étage où se trouve la cuisine.
     */
    public Cuisine (double superficie, int etage) {
        super(superficie, etage);
    }
}

// Classe fille
