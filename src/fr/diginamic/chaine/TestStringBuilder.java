package fr.diginamic.chaine;

/**
 * Classe exécutable permettant de comparer le temps d'exécution de deux
 * façons de construire une longue chaîne de caractères : avec StringBuilder
 * et avec la concaténation de String (opérateur +).
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestStringBuilder {

    /**
     * Point d'entrée du test : construit une chaîne contenant les nombres
     * de 1 à 100000 avec chaque méthode et affiche le temps écoulé
     * en millisecondes.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {


       // Chrono début
        long debut = System.currentTimeMillis();

        // StringBuilder
        StringBuilder builder = new StringBuilder();

        for (int i = 1; i <= 100000; i++) {
            builder.append(i);
        }

        // Chrono fin
        long fin = System.currentTimeMillis();

        System.out.println("Résultat StringBuilder terminé");
        System.out.println("Temps : " + (fin - debut) + " ms");


        fin = System.currentTimeMillis();
        System.out.println("Temps écoulé en millisecondes :" + (fin - debut));

        // VERSION STRING BUILDER

        long debut1 = System.currentTimeMillis();

        StringBuilder builder1 = new StringBuilder();

        for (int i = 1; i <= 100000; i++) {
            builder1.append(i);
        }

        long fin1 = System.currentTimeMillis();

        System.out.println("StringBuilder : " + (fin1 - debut1) + " ms");

        // VERSION STRING + "+"

        long debut2 = System.currentTimeMillis();

        String resultat = "";

        for (int i = 1; i <= 100000; i++) {
            resultat = resultat + i;
        }

        long fin2 = System.currentTimeMillis();

        System.out.println("String + concat : " + (fin2 - debut2) + " ms");



    }
}
