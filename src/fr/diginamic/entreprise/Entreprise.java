package fr.diginamic.entreprise;

import java.util.ArrayList;

/**
 * Classe représentant une entreprise avec son nom et ses employés.
 * Elle permet d'ajouter et de rechercher des employés, et de calculer
 * la somme des salaires.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Entreprise {

    // Nom de l'entreprise
    private String nom;

    // Liste des employés de l'entreprise
    private ArrayList<Employe> employes;

    // Constructeur
    /**
     * Construit une entreprise avec son nom et une liste d'employés vide.
     *
     * @param nom Le nom de l'entreprise.
     */
    public Entreprise(String nom) {

        // On récupère le nom passé en paramètre
        this.nom = nom;

        // On crée une liste vide d'employés
        this.employes = new ArrayList<>();

    }

    // Permet d'ajouter un employé dans la liste
    /**
     * Ajoute un employé à l'entreprise.
     *
     * @param employe L'employé à ajouter.
     */
    public void ajouterEmploye(Employe employe) {

        employes.add(employe);

    }

    // Calcule la somme de tous les salaires
    /**
     * Calcule la somme des salaires de tous les employés.
     *
     * @return Le total des salaires, ou 0 si l'entreprise n'a aucun employé.
     */
    public double calculerSalaire() {

        double total = 0;

        // On parcourt toute la liste
        for (int i = 0; i < employes.size(); i++) {

            // On ajoute le salaire de chaque employé
            total = total + employes.get(i).getSalaire();

        }

        return total;

    }

    // Recherche un employé grâce à son nom
    /**
     * Recherche un employé à partir de son nom.
     *
     * @param nom Le nom de l'employé recherché.
     * @return Le premier employé trouvé, ou null si aucun ne correspond.
     */
    public Employe chercherEmploye(String nom) {

        // On parcourt la liste
        for (int i = 0; i < employes.size(); i++) {

            // Si le nom correspond
            if (employes.get(i).getNom().equals(nom)) {

                // On retourne l'employé trouvé
                return employes.get(i);

            }

        }

        // Aucun employé trouvé
        return null;

    }

    // Retourne les employés dont le salaire est compris
    // entre min et max
    /**
     * Recherche les employés dont le salaire est compris entre deux
     * montants (inclus).
     *
     * @param min Le salaire minimum.
     * @param max Le salaire maximum.
     * @return La liste des employés trouvés (vide si aucun ne correspond).
     */
    public ArrayList<Employe> chercherParSalaire(double min, double max) {

        // Nouvelle liste pour stocker le résultat
        ArrayList<Employe> resultat = new ArrayList<>();

        // On parcourt tous les employés
        for (int i = 0; i < employes.size(); i++) {

            // Si le salaire est compris entre min et max
            if (employes.get(i).getSalaire() >= min
                    && employes.get(i).getSalaire() <= max) {

                // On ajoute l'employé dans la liste résultat
                resultat.add(employes.get(i));

            }

        }

        // On retourne la liste
        return resultat;

    }

}
