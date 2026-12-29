package fr.diginamic.Operations.TestEssaies.fr.diginamic;

import fr.diginamic.salaire.Pigiste;
import fr.diginamic.salaire.Salarie;


/**
 * Classe exécutable permettant de tester les classes Salarie et Pigiste :
 * création des objets, calcul du salaire et affichage des données.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestIntervenant {

    /**
     * Point d'entrée du test : crée un salarié et un pigiste, affiche
     * leur salaire, puis l'ensemble de leurs données.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {

        // Création d'un salarié
        Salarie salarie = new Salarie(
                "Dupont",
                "Jean",
                2300);

        // Création d'un pigiste
        Pigiste pigiste = new Pigiste(
                "Martin",
                "Sophie",
                18,
                120);

        // Test du calcul du salaire
        System.out.println("Salaire du salarié : "
                + salarie.getSalaire());

        System.out.println("Salaire du pigiste : "
                + pigiste.getSalaire());

        System.out.println();

        // Affichage complet
        salarie.afficherDonnees();

        pigiste.afficherDonnees();

    }

}
