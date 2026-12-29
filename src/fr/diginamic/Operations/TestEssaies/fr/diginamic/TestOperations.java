package fr.diginamic.Operations.TestEssaies.fr.diginamic;

import fr.diginamic.Operations.Operations;

/**
 * Classe exécutable permettant de tester la méthode statique calcul
 * de la classe Operations avec les quatre opérateurs de base.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestOperations {

    /**
     * Point d'entrée du test : affiche le résultat d'une addition, d'une
     * soustraction, d'une multiplication et d'une division.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {

        // Test de l'addition
        System.out.println("10 + 5 = "
                + Operations.calcul(10, 5, '+'));

        // Test de la soustraction
        System.out.println("10 - 5 = "
                + Operations.calcul(10, 5, '-'));

        // Test de la multiplication
        System.out.println("10 * 5 = "
                + Operations.calcul(10, 5, '*'));

        // Test de la division
        System.out.println("10 / 5 = "
                + Operations.calcul(10, 5, '/'));

       /* // Test d'un opérateur qui n'existe pas
        System.out.println("Test opérateur inconnu : "
                + Operations.calcul(10, 5, '%')); */

    }

}
