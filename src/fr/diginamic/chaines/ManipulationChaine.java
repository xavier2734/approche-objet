package fr.diginamic.chaines;


import fr.diginamic.Operations.entites1.Salarie;

/**
 * Classe exécutable permettant de découvrir les principales méthodes
 * de la classe String : charAt, length, indexOf, substring, toUpperCase,
 * toLowerCase, split et replace.
 *
 * @author xavier2734
 * @version 1.0
 */
public class ManipulationChaine {

    /**
     * Point d'entrée du programme : analyse une chaîne contenant un nom,
     * un prénom et un salaire séparés par des points-virgules, puis crée
     * un salarié à partir des morceaux obtenus.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {



    String chaine = "Durand;Marcel;2 523.5";

    System.out.println("Chaîne : " + chaine);

        System.out.println("-----------------------------");

    char premierCaractere = chaine.charAt(0);  // Utilisation de la méthode charAt(int index)

        System.out.println("Premier caractère : " + premierCaractere); //

        System.out.println("-----------------------------");


        System.out.println("Longueur : " + chaine.length());  // Utilisation de la méthode length() pour afficher
                                                              // la longueur de la chaîne de caractères

        System.out.println("-----------------------------");

    int indexPointVirgule = chaine.indexOf(';');  // Utilisation de la méthode indexOf(char c) pour
                                                  // afficher l’index du premier « ; » contenu
                                                  // dans la chaîne de caractères.

        System.out.println("Premier ';' trouvé à l'index : "
                + indexPointVirgule);

        System.out.println("-----------------------------");


    String nom = chaine.substring(0, indexPointVirgule);  // Utilisation de la méthode substring(int start, int end), qui permet
                                                          // d’extraire une portion de chaîne de caractères comprise entre
                                                          // un index de début (inclus) et un index de fin (exclu).
    System.out.println("Nom : " + nom);

        System.out.println("-----------------------------");


        System.out.println("Nom en MAJUSCULES : "  // Utilisation de la méthode toUpperCase() pour afficher le nom de famille en majuscules
                + nom.toUpperCase());

        System.out.println("-----------------------------");


        System.out.println("Nom en minuscules : "  // Utilisation de la méthode toLowerCase() pour afficher le nom de famille en minuscules
                + nom.toLowerCase());

        System.out.println("-----------------------------");


    String[] morceaux = chaine.split(";");  // Utilisation de la méthode split pour découper la chaîne de caractères
                                                  // en morceaux. Le séparateur est le caractère « ; ». Cette méthode
                                                  // retourne un tableau.

        System.out.println("Contenu du tableau :");  // On affiche le tableau ainsi obtenu
        for (String morceau : morceaux) {
            System.out.println(morceau);

    }



        String sansEspace = morceaux[2].replace(" ", "");
        double salaire = Double.parseDouble(sansEspace);
        System.out.println(salaire);
                Salarie nvSalarie = new Salarie(morceaux[0], morceaux[1], salaire);  // Création du salarié à partir des morceaux

        System.out.println("-----------------------------");

        // Affichage du salarié avec les getters
        System.out.println("Salarié : " + nvSalarie.getNom() + " "
                + nvSalarie.getPrenom() + ", salaire : " + nvSalarie.getSalaire());
}
}
