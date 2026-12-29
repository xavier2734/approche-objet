package fr.diginamic.CalculateurDevis;

import java.util.ArrayList;

/**
 * Classe représentant une commande, identifiée par un numéro et composée
 * d'une liste de lignes de commande. Elle permet d'ajouter ou de supprimer
 * des lignes, de calculer le montant total HT et d'afficher le détail.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Commande {

    /** Numéro de la commande. */
    private int numero;

    /** Liste des lignes qui composent la commande (vide à la création). */
    private ArrayList<LigneCommande> lignes = new ArrayList<>();

    /**
     * Construit une commande à partir de son numéro.
     *
     * @param numero Le numéro de la commande.
     */
    public Commande(int numero) {
        this.numero = numero;
    }

    /**
     * Retourne le numéro de la commande.
     *
     * @return Le numéro de la commande.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Retourne la liste des lignes de la commande.
     *
     * @return La liste des lignes de commande.
     */
    public ArrayList<LigneCommande> getLignes() {
        return lignes;
    }

    /**
     * Ajoute une ligne à la fin de la commande.
     *
     * @param ligne La ligne de commande à ajouter.
     */
    public void ajouterLigne(LigneCommande ligne) {
        lignes.add(ligne);
    }

    /**
     * Supprime la ligne située à l'indice donné.
     * Si l'indice n'existe pas dans la liste, rien n'est supprimé.
     *
     * @param indice L'indice de la ligne à supprimer (commence à 0).
     */
    public void supprimerLigne(int indice) {

        // On vérifie que l'indice existe bien dans la liste avant de supprimer
        if (indice >= 0 && indice < lignes.size()) {
            lignes.remove(indice);
        }
    }

    /**
     * Calcule le montant total HT de la commande en additionnant
     * le total HT de chaque ligne.
     *
     * @return Le montant total HT de la commande (0 si elle ne contient aucune ligne).
     */
    public double montantTotalHT() {

        // Le total démarre à 0
        double total = 0;

        // Pour chaque ligne de la commande, on ajoute son total HT au total général
        for (LigneCommande ligne : lignes) {
            total += ligne.getTotalHT();
        }

        return total;
    }

    /**
     * Affiche dans la console le numéro de la commande, le détail
     * de chaque ligne précédée de son indice, puis le total HT.
     */
    public void afficher() {

        // Affichage de l'en-tête avec le numéro de la commande
        System.out.println("Commande n° " + numero);

        // Affichage de chaque ligne avec son indice (utile pour la suppression)
        for (int i = 0; i < lignes.size(); i++) {

            System.out.println(i + " - " + lignes.get(i));
        }

        // Affichage du montant total HT
        System.out.println("Total HT : " + montantTotalHT());
    }

}
