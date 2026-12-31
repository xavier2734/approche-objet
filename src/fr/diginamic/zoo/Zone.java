package fr.diginamic.zoo;

import java.util.ArrayList;

/**
 * Classe représentant une zone du zoo, avec un nom et une liste d'animaux.
 * Elle sert de classe mère aux différentes zones du zoo.
 *
 * @author xavier2734
 * @version 1.0
 */
public class Zone {

    /** Nom de la zone. */
    private String nom;  // Nom de la zone

    /** Liste des animaux de la zone. */
    private ArrayList<Animal> animaux;  // Liste des animaux de la zone

    /**
     * Construit une zone avec son nom et une liste d'animaux vide.
     *
     * @param nom Le nom de la zone.
     */
    public Zone(String nom) {  // Constructeur

        this.nom = nom;  // On enregistre le nom
        this.animaux = new ArrayList<>();  // On crée une liste vide d'animaux
    }

    /**
     * Ajoute un animal à la zone.
     *
     * @param animal L'animal à ajouter.
     */
    public void ajouterAnimal(Animal animal) {  // Ajouter un animal
        animaux.add(animal);
    }

    /**
     * Retourne le nom de la zone.
     *
     * @return Le nom de la zone.
     */
    public String getNom() {  // Getter du nom
        return nom;
    }

    /**
     * Retourne la liste des animaux de la zone.
     *
     * @return La liste des animaux.
     */
    public ArrayList<Animal> getAnimaux() { // Getter de la liste d'animaux
        return animaux;
    }
}
// private = protégé (on ne touche pas directement)
// getters = lire
// setters = modifier
// constructeur = créer l’objet
// equals = comparer
// toString = afficher proprement
