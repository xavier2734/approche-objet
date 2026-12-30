package fr.diginamic.maison;

/**
 * Classe représentant des WC. Elle hérite de Piece.
 *
 * @author xavier2734
 * @version 1.0
 */
public class WC extends Piece{

    /**
     * Construit des WC avec leur superficie et leur étage.
     *
     * @param superficie La superficie des WC.
     * @param etage      L'étage où se trouvent les WC.
     */
    public WC (double superficie, int etage) {
        super(superficie, etage);
    }
}

// Classe fille
