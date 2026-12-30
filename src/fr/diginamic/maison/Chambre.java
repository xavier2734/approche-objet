package fr.diginamic.maison;

/**
 * Classe représentant une chambre. Elle hérite de Piece.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Chambre extends Piece {

    /**
     * Construit une chambre avec sa superficie et son étage.
     *
     * @param superficie La superficie de la chambre.
     * @param etage      L'étage où se trouve la chambre.
     */
    public Chambre (double superficie, int etage){
        super(superficie, etage);
    }
}

// Classe fille
