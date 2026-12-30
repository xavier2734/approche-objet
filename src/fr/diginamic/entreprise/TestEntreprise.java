package fr.diginamic.entreprise;

import java.util.ArrayList;

/**
 * Classe exécutable permettant de tester les classes Entreprise et Employe :
 * ajout d'employés, somme des salaires et recherches.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestEntreprise {

    /**
     * Point d'entrée du test : crée une entreprise avec quatre employés,
     * affiche la somme des salaires, puis recherche un employé par son nom
     * et les employés dont le salaire est compris entre 2000 et 3000.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {

        // Création de l'entreprise
        Entreprise entreprise = new Entreprise("toto");

        // Ajout des employés
        entreprise.ajouterEmploye(new Employe("Martin", "Paul", 1800));
        entreprise.ajouterEmploye(new Employe("Durand", "Julie", 2500));
        entreprise.ajouterEmploye(new Employe("Petit", "Lucas", 3200));
        entreprise.ajouterEmploye(new Employe("Bernard", "Emma", 2100));

        // Affichage de la somme des salaires
        System.out.println("Somme des salaires : "
                + entreprise.calculerSalaire());

        System.out.println();

        // Recherche d'un employé par son nom
        Employe employe = entreprise.chercherEmploye("Martin");

        // On vérifie que l'employé existe avant de l'afficher
        if (employe != null) {

            System.out.println("Employé trouvé : "
                    + employe.getNom() + " "
                    + employe.getPrenom());

        }

        System.out.println();

        // Recherche des employés dont le salaire est compris entre 2000 et 3000
        ArrayList<Employe> liste = entreprise.chercherParSalaire(2000, 3000);

        // Affichage des employés trouvés
        for (int i = 0; i < liste.size(); i++) {

            System.out.println(liste.get(i).getNom() + " "
                    + liste.get(i).getPrenom());

        }

    }

}
