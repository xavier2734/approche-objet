package fr.diginamic.Operations;

/**
 * Classe représentant un théâtre avec une capacité maximale. Elle permet
 * d'inscrire des clients dans la limite des places disponibles et de
 * calculer la recette totale.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Theatre {

    // private : élément à usage interne de la classe, invisible de l'extérieur
    // visibilité package : élément utilisable seulement par des
    // classes situées dans le même package

    private String nom;   // Nom du théâtre
    private int capaciteMax;  // Nombre maximum de personnes
    private int totalClients;  // Nombre de clients déjà inscrits
    private double recetteTotale;  // Argent gagné grâce aux ventes

    /**
     * Construit un théâtre sans aucun client inscrit et avec une recette à 0.
     *
     * @param nom         Le nom du théâtre.
     * @param capaciteMax Le nombre maximum de clients.
     */
    public Theatre(String nom, int capaciteMax) { // Constructeur

        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.totalClients = 0;
        this.recetteTotale = 0;

    }

    /**
     * Inscrit un groupe de clients s'il reste assez de places et met à jour
     * la recette. Sinon, affiche une erreur et n'inscrit personne.
     *
     * @param nbClients Le nombre de clients à inscrire.
     * @param prixPlace Le prix d'une place.
     */
    public void inscrire(int nbClients, double prixPlace) {


        if (totalClients + nbClients <= capaciteMax) {  // Vérification si les nouveaux clients peuvent encore entrer
            totalClients += nbClients;  // On ajoute les clients
            recetteTotale += nbClients * prixPlace;  // On ajoute l'argent gagné

            System.out.println(nbClients + " client(s) inscrit(s).");  // Affichage du nombre d'inscrits
        } else {

            System.out.println("Erreur : capacité maximale atteinte !");  // Plus assez de place dans le théâtre
        }

    }

    /**
     * Retourne le nombre total de clients inscrits.
     *
     * @return Le nombre total de clients.
     */
    public int getTotalClients() { // renvoie le nombre de clients
        return totalClients;
    }

    /**
     * Retourne la recette totale du théâtre.
     *
     * @return La recette totale.
     */
    public double getRecetteTotale() { // renvoie la recette totale
        return recetteTotale;
    }

    /**
     * Retourne le nom du théâtre.
     *
     * @return Le nom du théâtre.
     */
    public String getNom() {  // renvoie le nom du théâtre
        return nom;
    }

    /**
     * Retourne la capacité maximale du théâtre.
     *
     * @return Le nombre maximum de clients.
     */
    public int getCapaciteMax() {  // renvoie le nombre de places max
        return capaciteMax;
    }



}
