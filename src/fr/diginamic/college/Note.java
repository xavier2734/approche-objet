package fr.diginamic.college;
/**
 * Représente une note d'un élève dans une matière.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Note {

    /** Valeur de la note. */
    private double valeur;

    /** Matière concernée par la note. */
    private String matiere;

    /**
     * Construit une note avec sa valeur et sa matière.
     *
     * @param valeur  La valeur de la note.
     * @param matiere La matière concernée.
     */
    public Note(double valeur, String matiere) {
        this.valeur = valeur;
        this.matiere = matiere;
    }

    /**
     * Retourne la valeur de la note.
     *
     * @return La valeur de la note.
     */
    public double getValeur() {
        return valeur;
    }

    /**
     * Retourne la matière concernée par la note.
     *
     * @return La matière de la note.
     */
    public String getMatiere() {
        return matiere;
    }
}
