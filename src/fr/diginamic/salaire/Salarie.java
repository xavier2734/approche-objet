package fr.diginamic.salaire;

/**
 * Classe représentant un salarié payé avec un salaire mensuel fixe.
 * Elle hérite de Intervenant.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Salarie extends Intervenant{ 

    // Salaire mensuel fixe
    private double salaireMensuel;

    /**
     * Construit un salarié avec toutes ses informations.
     *
     * @param nom            Le nom du salarié.
     * @param prenom         Le prénom du salarié.
     * @param salaireMensuel Le salaire mensuel du salarié.
     */
    public Salarie(String nom, String prenom, double salaireMensuel) {

        // Initialise nom et prénom dans la classe mère
        super(nom, prenom);

        this.salaireMensuel = salaireMensuel;
    }

    // Retourne simplement le salaire mensuel
    /**
     * Retourne le salaire du salarié, c'est-à-dire son salaire mensuel.
     *
     * @return Le salaire du salarié.
     */
    @Override
    public double getSalaire() {

        return salaireMensuel;
    }

    // Retourne le statut
    /**
     * Retourne le statut de l'intervenant.
     *
     * @return Le texte "Salarié".
     */
    @Override
    public String getStatut() {

        return "Salarié";
    }

    /**
     * Retourne le salaire mensuel du salarié.
     *
     * @return Le salaire mensuel.
     */
    public double getSalaireMensuel() {
        return salaireMensuel;
    }
}
