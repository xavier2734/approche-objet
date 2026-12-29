package fr.diginamic.Operations.TestEssaies.fr.diginamic;

import fr.diginamic.maison.*;

/**
 * Classe exécutable permettant de tester la classe Maison : ajout de
 * différentes pièces, calcul des superficies, comptage des chambres
 * et contrôle des pièces invalides.
 *
 * @author xavier2734
 * @version 1.0
 */
public class TestMaison {

    /**
     * Point d'entrée du test : crée une maison, y ajoute des pièces, affiche
     * les superficies et le nombre de chambres, puis teste des cas invalides.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {

        Maison maison = new Maison();  // Création de la maison

        // Création des pièces
        maison.ajouterPiece(new Chambre(15, 1));
        maison.ajouterPiece(new Chambre(12, 1));
        maison.ajouterPiece(new Cuisine(10, 0));
        maison.ajouterPiece(new Salon(30, 0));
        maison.ajouterPiece(new SalleDeBain(8, 1));
        maison.ajouterPiece(new WC(3, 0));

        System.out.println("Surface totale : " + maison.superficieTotale());
        System.out.println("Surface RDC : " + maison.superficieEtage(0));
        System.out.println("Surface étage 1 : " + maison.superficieEtage(1));
        System.out.println("Surface des chambres : " + maison.superficieChambres());
        System.out.println("Nombre de chambres : " + maison.nombreChambres());

        // Ajoute des contrôles
        maison.ajouterPiece(null);  // Test null
        maison.ajouterPiece(new Chambre(-10, 1));  // Test superficie négative
        maison.ajouterPiece(new Cuisine(10, -2));  // Test étage négatif

    }
}
//  Méthode qui fonctionne pour toutes les pièces, lié a (<? extends Piece>) dans la classe Maison
//  System.out.println("Surface des chambres : " + maison.superficieType(Chambre.class));
//  System.out.println("Nombre de chambres : " + maison.nombrePiecesType(Chambre.class));
// exemple, ça remplace 5 méthodes :
/* maison.nombrePiecesType(Chambre.class);

maison.nombrePiecesType(Cuisine.class);

maison.nombrePiecesType(Salon.class);

maison.nombrePiecesType(WC.class);

maison.nombrePiecesType(SalleDeBain.class);*/
