package fr.diginamic.salaire;

/**
 * Classe représentant un pigiste payé selon le nombre de jours travaillés.
 * Elle hérite de Intervenant.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Pigiste extends Intervenant{

    // Nombre de jours travaillés
    private int nbJours;

    // Salaire gagné par jour
    private double montantJournalier;

    /**
     * Construit un pigiste avec toutes ses informations.
     *
     * @param nom               Le nom du pigiste.
     * @param prenom            Le prénom du pigiste.
     * @param nbJours           Le nombre de jours travaillés.
     * @param montantJournalier Le montant gagné par jour.
     */
    public Pigiste(String nom, String prenom, int nbJours, double montantJournalier) {

        // Initialise nom et prénom
        super(nom, prenom);

        this.nbJours = nbJours;
        this.montantJournalier = montantJournalier;
    }

    // Calcule le salaire du pigiste
    /**
     * Calcule le salaire du pigiste (nombre de jours x montant journalier).
     *
     * @return Le salaire du pigiste.
     */
    @Override
    public double getSalaire() {

        return nbJours * montantJournalier;
    }

    // Retourne le statut
    /**
     * Retourne le statut de l'intervenant.
     *
     * @return Le texte "Pigiste".
     */
    @Override
    public String getStatut() {

        return "Pigiste";
    }

    /**
     * Retourne le nombre de jours travaillés.
     *
     * @return Le nombre de jours travaillés.
     */
    public int getNbJours() {
        return nbJours;
    }

    /**
     * Retourne le montant gagné par jour.
     *
     * @return Le montant journalier.
     */
    public double getMontantJournalier() {
        return montantJournalier;
    }
}
