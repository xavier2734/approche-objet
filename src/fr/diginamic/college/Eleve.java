package fr.diginamic.college;

import java.util.ArrayList;


 // Un élève possède des notes

/**
 * Classe représentant un élève avec son nom, son prénom et ses notes.
 * Elle permet d'ajouter une note et de calculer la moyenne de l'élève,
 * toutes matières confondues ou dans une matière donnée.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Eleve {

    /** Nom de l'élève. */
    private String nom;

    /** Prénom de l'élève. */
    private String prenom;

    /** Liste des notes de l'élève. */
    private ArrayList<Note> notes;

    /**
     * Construit un élève avec son nom, son prénom et une liste de notes vide.
     *
     * @param nom    Le nom de l'élève.
     * @param prenom Le prénom de l'élève.
     */
    public Eleve(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.notes = new ArrayList<>();
    }

    /**
     * Ajoute une note à l'élève.
     *
     * @param note La note à ajouter.
     */
    public void ajouterNote(Note note) {
        notes.add(note);
    }

    /**
     * Calcule la moyenne de toutes les notes de l'élève,
     * toutes matières confondues.
     *
     * @return La moyenne de l'élève, ou 0 s'il n'a aucune note.
     */
    public double calculerMoyenne() {

        double somme = 0;

        // On additionne toutes les notes
        for (int i = 0; i < notes.size(); i++) {
            somme += notes.get(i).getValeur();
        }

        // Si l'élève n'a aucune note on retourne 0, sinon la moyenne
        return notes.isEmpty() ? 0 : somme / notes.size();
    }

    /**
     * Calcule la moyenne de l'élève dans une matière donnée.
     *
     * @param matiere La matière concernée.
     * @return La moyenne dans la matière, ou 0 si l'élève n'y a aucune note.
     */
    public double calculerMoyenne(String matiere) {

        double somme = 0;
        int count = 0;

        for (int i = 0; i < notes.size(); i++) {

            Note n = notes.get(i);

            // On garde uniquement les notes de la matière demandée
            if (n.getMatiere().equals(matiere)) {
                somme += n.getValeur();
                count++;
            }
        }

        // Si aucune note dans la matière on retourne 0, sinon la moyenne
        return count == 0 ? 0 : somme / count;
    }

    /**
     * Retourne le nom de l'élève.
     *
     * @return Le nom de l'élève.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom de l'élève.
     *
     * @return Le prénom de l'élève.
     */
    public String getPrenom() {
        return prenom;
    }
}
