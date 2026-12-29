package fr.diginamic.CalculateurDevis;

/**
 * Classe représentant une ligne de commande, composée du nom de l'article,
 * de la quantité commandée et du prix unitaire HT. Elle permet de calculer
 * le total HT de la ligne.
 *
 * @author xavier2734
 * @version 1.0
 */
public class LigneCommande {

    /** Nom de l'article commandé. */
    private String nom;

    /** Quantité commandée. */
    private int quantite;

    /** Prix unitaire HT de l'article. */
    private double prixUnitaireHT;

    /**
     * Construit une ligne de commande avec toutes ses informations.
     *
     * @param nom            Le nom de l'article.
     * @param quantite       La quantité commandée.
     * @param prixUnitaireHT Le prix unitaire HT de l'article.
     */
    public LigneCommande(String nom, int quantite, double prixUnitaireHT) {
        this.nom = nom;
        this.quantite = quantite;
        this.prixUnitaireHT = prixUnitaireHT;
    }

    /**
     * Calcule le total HT de la ligne (quantité x prix unitaire HT).
     *
     * @return Le total HT de la ligne.
     */
    public double getTotalHT() {
        return quantite * prixUnitaireHT;
    }

    /**
     * Retourne le nom de l'article.
     *
     * @return Le nom de l'article.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne la quantité commandée.
     *
     * @return La quantité commandée.
     */
    public int getQuantite() {
        return quantite;
    }

    /**
     * Retourne le prix unitaire HT de l'article.
     *
     * @return Le prix unitaire HT.
     */
    public double getPrixUnitaireHT() {
        return prixUnitaireHT;
    }

    /**
     * Retourne une représentation textuelle de la ligne de commande :
     * nom, quantité, prix unitaire HT et total HT.
     *
     * @return Le détail de la ligne sous forme de texte.
     */
    @Override
    public String toString() {
        return nom + " | Quantité : " + quantite + " | PU HT : " + prixUnitaireHT + " | Total : " + getTotalHT();
    }
}
