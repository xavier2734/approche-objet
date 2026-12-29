package fr.diginamic.banque.entites;
    /**
     * Classe représentant une opération de crédit sur un compte.
     * Elle hérite de Operation.
     *
     * @author xavier2734
     * @version 1.0
     */
    public class Credit extends Operation {

        /**
         * Construit une opération de crédit avec sa date et son montant.
         *
         * @param date    La date de l'opération.
         * @param montant Le montant de l'opération.
         */
        public Credit(String date, double montant) {  // constructeur

            super(date, montant);
        }

        /**
         * Retourne le type de l'opération.
         *
         * @return Le texte "CREDIT".
         */
        @Override
        public String getType() {
            return "CREDIT";
        }
    }
