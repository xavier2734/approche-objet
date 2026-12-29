package fr.diginamic.banque.entites;
/**
 * Classe représentant une opération de débit sur un compte.
 * Elle hérite de Operation.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Debit extends Operation {

    /**
     * Construit une opération de débit avec sa date et son montant.
     *
     * @param date    La date de l'opération.
     * @param montant Le montant de l'opération.
     */
    public Debit(String date, double montant) {  // constructeur
        super(date, montant);
    }

    /**
     * Retourne le type de l'opération.
     *
     * @return Le texte "DEBIT".
     */
    @Override
    public String getType() {
        return "DEBIT";
    }
}
