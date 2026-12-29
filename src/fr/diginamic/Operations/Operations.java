package fr.diginamic.Operations;

/**
 * Classe utilitaire permettant d'effectuer les quatre opérations de base
 * (addition, soustraction, multiplication et division) sur deux nombres.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Operations {

    /**
     * Effectue le calcul correspondant à l'opérateur donné.
     *
     * @param a         Le premier nombre.
     * @param b         Le deuxième nombre.
     * @param operateur L'opérateur à appliquer : '+', '-', '*' ou '/'.
     * @return Le résultat du calcul, ou 0 si l'opérateur est inconnu.
     */
    public static double calcul(double a, double b, char operateur) {

        // Si l'opérateur est +
        if (operateur == '+') {
            return a + b;
        }

        // Si l'opérateur est -
        if (operateur == '-') {
            return a - b;
        }

        // Si l'opérateur est *
        if (operateur == '*') {
            return a * b;
        }

        // Si l'opérateur est /
        if (operateur == '/') {

           /* // Petite sécurité pour éviter une division par zéro
            if (b == 0) {
                System.out.println("Erreur : division par zéro.");
                return 0;
            }*/

            return a / b;
        }

       /* // Si l'utilisateur tape un opérateur inconnu
        System.out.println("Opérateur inconnu.");*/

        return 0;
    }

}
