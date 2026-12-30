package fr.diginamic.recensement;

import fichier.Ville;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/**
 * Classe de service destinée à charger les villes du fichier de recensement.
 *
 * @author xavier2734
 * @version 1.0
 */
public class RecensementService {

    /**
     * Prépare la liste des villes du recensement.
     * La lecture du fichier n'est pas encore réalisée.
     *
     * @return Une liste de villes vide pour le moment.
     */
    public static ArrayList<Ville> chargerFichier() {

        ArrayList<Ville> villes = new ArrayList<>();
        Path pathFichier = Paths.get("C:desktop/approche-objet/recensement.csv");

        return villes;


    }
}
