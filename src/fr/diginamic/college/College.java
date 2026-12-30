package fr.diginamic.college;


import java.util.ArrayList;

/**
 * Collège = contient plusieurs classes.
 * Cette classe permet d'ajouter une classe scolaire au collège
 * et de la rechercher par son nom.
 *
 * @author xavier2734
 * @version 1.0
 */
public class College {

    /** Nom du collège. */
    private String nom;

    /** Liste des classes du collège. */
    private ArrayList<Classe> classes;

    /**
     * Construit un collège avec son nom et une liste de classes vide.
     *
     * @param nom Le nom du collège.
     */
    public College(String nom) {
        this.nom = nom;
        this.classes = new ArrayList<>();
    }

    /**
     * Ajoute une classe au collège.
     *
     * @param c La classe à ajouter.
     */
    public void ajouterClasse(Classe c) {
        classes.add(c);
    }

    /**
     * Recherche une classe du collège à partir de son nom.
     *
     * @param nom Le nom de la classe recherchée.
     * @return La classe trouvée, ou null si aucune classe ne correspond.
     */
    public Classe findClasse(String nom) {

        // On parcourt la liste jusqu'à trouver la classe avec le même nom
        for (int i = 0; i < classes.size(); i++) {

            Classe c = classes.get(i);

            if (c.getNom().equals(nom)) {
                return c;
            }
        }

        // Aucune classe trouvée
        return null;
    }
}

// Le schéma :
// College
//    ↓ contient
//       Classes
//       ↓ contient
//        Eleves
//       ↓ contient
//        Notes
