package fr.diginamic.recensement;

import fichier.Ville;

import java.util.ArrayList;

/**
 * Classe représentant un département, identifié par un code et composé
 * d'une liste de villes. Elle permet d'ajouter une ville et de calculer
 * la population totale du département.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Departement {

    /** Code du département. */
    private String code; // Code du département

    /** Liste des villes du département. */
    private ArrayList<Ville> villes; // Liste des villes du département

    /**
     * Construit un département avec son code et une liste de villes vide.
     *
     * @param code Le code du département.
     */
    public Departement(String code) {  // Constructeur
        this.code = code;
        this.villes = new ArrayList<>();
    }

    /**
     * Ajoute une ville au département.
     *
     * @param ville La ville à ajouter.
     */
    public void ajouterVille(Ville ville) {  // Ajouter une ville dans le département
        villes.add(ville);
    }

    /**
     * Calcule la population totale du département en additionnant
     * la population de chaque ville.
     *
     * @return La population totale, ou 0 si le département n'a aucune ville.
     */
    public int calculerPopulation() {  // Calcul de la population totale du département
        int total = 0;
        for (int i = 0; i < villes.size(); i++) {
            total = total + villes.get(i).getPopulation();
        }
        return total;
    }

    /**
     * Retourne le code du département.
     *
     * @return Le code du département.
     */
    public String getCode() {  // Getter
        return code;
    }

    /**
     * Retourne la liste des villes du département.
     *
     * @return La liste des villes.
     */
    public ArrayList<Ville> getVilles() {
        return villes;
    }
}
