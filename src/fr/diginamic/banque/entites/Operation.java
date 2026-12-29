package fr.diginamic.banque.entites;

/**
 * Classe abstraite représentant une opération bancaire, avec une date
 * et un montant. Elle sert de classe mère à Credit et Debit.
 *
 * @author xavier2734
 * @version 1.0
 */
public abstract class Operation {


    /** Date de l'opération. */
    protected String date;  // protected = classe parent + classes enfants (classes filles) + classes du même package


    /** Montant de l'opération. */
    protected double montant; // protected = classe parent + classes enfants (classes filles) + classes du même package


    /**
     * Initialise la date et le montant de l'opération.
     * Ce constructeur est appelé par les classes filles avec super().
     *
     * @param date    La date de l'opération.
     * @param montant Le montant de l'opération.
     */
    public Operation(String date, double montant) { // constructeur
        this.date = date;
        this.montant = montant;
    }

    /**
     * Retourne le type de l'opération. Chaque classe fille
     * doit redéfinir cette méthode.
     *
     * @return Le type de l'opération.
     */
    public abstract String getType(); // méthode abstraite, "vide" (sans corps) : la classe abstraite ne peut pas être instanciée,
                                      // les classes filles peuvent

    /**
     * Retourne la date de l'opération.
     *
     * @return La date de l'opération.
     */
    public String getDate() {  // renvoie la date
        return date;
    }

    /**
     * Retourne le montant de l'opération.
     *
     * @return Le montant de l'opération.
     */
    public double getMontant() {  // renvoie le montant
        return montant;
    }
}
