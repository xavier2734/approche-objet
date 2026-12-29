package fr.diginamic.Operations.TestEssaies.fr.diginamic;

import  fr.diginamic.Operations.Theatre;

public class TestTheatre {

    public static void main(String[] args) {

package fr.diginamic.Operations.TestEssaies.fr.diginamic;

import  fr.diginamic.Operations.Theatre;

/**
 * Classe exécutable permettant de tester la classe Theatre : inscription
 * de clients, dépassement de la capacité et calcul de la recette totale.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestTheatre {

    /**
     * Point d'entrée du test : crée un théâtre, effectue des réservations
     * dont une qui dépasse la capacité, puis affiche le nombre total
     * de clients et la recette totale.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {


        Theatre theatre = new Theatre("Le Grand Rex", 100);  // Création d'un nouveau théâtre

        System.out.println("Nom : " + theatre.getNom());
        System.out.println("Capacité : " + theatre.getCapaciteMax());

        System.out.println();

        // Trois réservations
        theatre.inscrire(20, 15);
        theatre.inscrire(30, 15);
        theatre.inscrire(40, 15);

        // Dépassement de la capacité theatre
        theatre.inscrire(20, 15);

        System.out.println();

        System.out.println("Nombre total de clients : "
                + theatre.getTotalClients());
        System.out.println("Recette totale : "
                + theatre.getRecetteTotale() + " €");

    }
}
        Theatre theatre = new Theatre("Le Grand Rex", 100);  // Création d'un nouveau théâtre

        System.out.println("Nom : " + theatre.getNom());
        System.out.println("Capacité : " + theatre.getCapaciteMax());

        System.out.println();

        // Trois réservations
        theatre.inscrire(20, 15);
        theatre.inscrire(30, 15);
        theatre.inscrire(40, 15);

        // Dépassement de la capacité theatre
        theatre.inscrire(20, 15);

        System.out.println();

        System.out.println("Nombre total de clients : "
                + theatre.getTotalClients());
        System.out.println("Recette totale : "
                + theatre.getRecetteTotale() + " €");

    }
}
