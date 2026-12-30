package fr.diginamic.maison;

/**
 * Classe représentant un salon. Elle hérite de Piece.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Salon extends Piece{

    /**
     * Construit un salon avec sa superficie et son étage.
     *
     * @param superficie La superficie du salon.
     * @param etage      L'étage où se trouve le salon.
     */
    public Salon (double superficie, int etage) {
        super(superficie, etage);
    }
}

// Classe fille
