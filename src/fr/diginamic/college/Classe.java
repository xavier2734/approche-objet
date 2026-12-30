package fr.diginamic.college;

import java.util.ArrayList;


 //  Classe scolaire (6A, 5B...)

/**
 * Classe représentant une classe scolaire, identifiée par un nom et composée
 * d'une liste d'élèves. Elle permet d'ajouter et de rechercher un élève,
 * et de calculer la moyenne de la classe.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Classe {

    /** Nom de la classe (6A, 5B...). */
    private String nom;

    /** Liste des élèves de la classe. */
    private ArrayList<Eleve> eleves;

    /**
     * Construit une classe avec son nom et une liste d'élèves vide.
     *
     * @param nom Le nom de la classe.
     */
    public Classe(String nom) {
        this.nom = nom;
        this.eleves = new ArrayList<>();
    }

    /**
     * Ajoute un élève à la classe.
     *
     * @param eleve L'élève à ajouter.
     */
    public void ajouterEleve(Eleve eleve) {
        eleves.add(eleve);
    }

    /**
     * Recherche un élève de la classe à partir de son nom et de son prénom.
     *
     * @param nom    Le nom de l'élève recherché.
     * @param prenom Le prénom de l'élève recherché.
     * @return L'élève trouvé, ou null si aucun élève ne correspond.
     */
    public Eleve findEleve(String nom, String prenom) {

        // On parcourt la liste jusqu'à trouver l'élève avec le même nom et le même prénom
        for (int i = 0; i < eleves.size(); i++) {

            Eleve e = eleves.get(i);
            if (e.getNom().equals(nom) && e.getPrenom().equals(prenom)) {
                return e;
            }
        }

        // Aucun élève trouvé
        return null;
    }

    /**
     * Calcule la moyenne générale de la classe à partir de la moyenne
     * de chaque élève.
     *
     * @return La moyenne générale de la classe, ou 0 si elle n'a aucun élève.
     */
    public double calculerMoyenne() {

        double somme = 0;
        int count = 0;

        // On additionne la moyenne générale de chaque élève
        for (int i = 0; i < eleves.size(); i++) {

            Eleve e = eleves.get(i);
            somme += e.calculerMoyenne();
            count++;
        }
        // Si la classe est vide on retourne 0, sinon la moyenne
        return count == 0 ? 0 : somme / count;
    }

    /**
     * Calcule la moyenne de la classe dans une matière donnée à partir
     * de la moyenne de chaque élève dans cette matière.
     *
     * @param matiere La matière concernée.
     * @return La moyenne de la classe dans la matière, ou 0 si elle n'a aucun élève.
     */
    public double calculerMoyenne(String matiere) {

        double somme = 0;
        int count = 0;

        // On additionne la moyenne de chaque élève dans la matière
        for (int i = 0; i < eleves.size(); i++) {

            Eleve e = eleves.get(i);
            somme += e.calculerMoyenne(matiere);
            count++;
        }
        // Si la classe est vide on retourne 0, sinon la moyenne
        return count == 0 ? 0 : somme / count;
    }

    /**
     * Retourne le nom de la classe.
     *
     * @return Le nom de la classe.
     */
    public String getNom() {
        return nom;
    }
}
