package fr.diginamic.maison;

/**
 * Classe représentant une salle de bain. Elle hérite de Piece.
 *
 * @author xavier2734
 * @version 1.0
 */
public class SalleDeBain extends Piece{

    /**
     * Construit une salle de bain avec sa superficie et son étage.
     *
     * @param superficie La superficie de la salle de bain.
     * @param etage      L'étage où se trouve la salle de bain.
     */
    public SalleDeBain (double superficie, int etage) {
        super(superficie, etage);
    }
}

// Classe fille
