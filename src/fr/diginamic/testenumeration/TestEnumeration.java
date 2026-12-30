package fr.diginamic.testenumeration;

/**
 * Classe exécutable permettant de tester l'énumération Saison :
 * parcours des saisons, recherche par nom et recherche par numéro.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestEnumeration {


    /**
     * Point d'entrée du test : affiche toutes les saisons, puis retrouve
     * une saison à partir de son nom et une autre à partir de son numéro.
     */
        public static void main(String[] args) {
        for (Saison saison : Saison.values()) {  //  Utilisez une boucle pour afficher toutes les saisons
            System.out.println(saison.getNom());
        }
       // System.out.println();
        String nom = "ETE";// Utilisez une méthode de base des énumérations pour retrouver et afficher le
                           //  libellé de l’instance de Saison dont le nom est ETE.
        Saison saison = Saison.valueOf(nom);
        System.out.println("Climat : " + saison.getNom());

        int numero = 3 ;  //  Développez une méthode dans votre énumération qui retourne une instance
                          //  de Saison en fonction du numéro d’ordre. Utilisez cette méthode afin de vérifier
                          //  que c’est bien AUTOMNE qui est retournée lorsque vous la testez avec la variable numero
        Saison chiffre = Saison.getSaisonParNumero(numero);
        System.out.println(chiffre);

    }
}
