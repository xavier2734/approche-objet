package fr.diginamic.Operations;

import java.util.Arrays;

public class CalculMoyenne {

    private double[] valeurs = new doupackage fr.diginamic.Operations;

import java.util.Arrays;

/**
 * Classe permettant de calculer la moyenne d'une série de nombres.
 * Les valeurs sont ajoutées une par une dans un tableau qui s'agrandit
 * à chaque ajout.
 *
 * @author xavier2734
 * @version 1.0
 */
public class CalculMoyenne {

    /** Tableau des valeurs ajoutées (vide à la création). */
    private double[] valeurs = new double[0];  // Tableau qui va contenir tous les nombres


   // Méthode qui ajoute un nombre dans le tableau.

    /**
     * Ajoute une valeur à la fin du tableau.
     *
     * @param valeur La valeur à ajouter.
     */
    public void ajout(double valeur) {
        valeurs = Arrays.copyOf(valeurs, valeurs.length + 1);  // On agrandit le tableau d'une case
        valeurs[valeurs.length - 1] = valeur;  // On place la nouvelle valeur dans la dernière case

    }
     // Calcul de la moyenne.

    /**
     * Calcule la moyenne des valeurs ajoutées.
     *
     * @return La moyenne des valeurs, ou 0 si aucune valeur n'a été ajoutée.
     */
    public double calcul() {
        if (valeurs.length == 0) {  // Si le tableau est vide
            return 0;
        }
        double somme = 0;

        for (double valeur : valeurs) {  // On additionne toutes les valeurs
            somme += valeur;
        }

        return somme / valeurs.length;  // On retourne la moyenne

    }
}ble[0];  // Tableau qui va contenir tous les nombres


   // méthode qui un nombre dans le tableau.

    public void ajout(double valeur) {
        valeurs = Arrays.copyOf(valeurs, valeurs.length + 1);  // On agrandit le tableau d'une case
        valeurs[valeurs.length - 1] = valeur;  // On place la nouvelle valeur dans la dernière case

    }
     // Calcule de la moyenne.

    public double calcul() {
        if (valeurs.length == 0) {  // Si le tableau est vide
            return 0;
        }
        double somme = 0;

        for (double valeur : valeurs) {  // On additionne tous
            somme += valeur;
        }

        return somme / valeurs.length;  // On retourne la moyenne

    }
}
