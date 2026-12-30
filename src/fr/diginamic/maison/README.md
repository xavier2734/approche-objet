# Dossier : maison

Ce dossier modélise une maison composée de différentes pièces (`Maison`, `Piece` et ses classes filles), mettant en pratique l'héritage, les classes abstraites, le polymorphisme et la manipulation de tableaux d'objets.

## Fichiers du dossier

### 1. Piece.java
* **Objectif** : Définir la base commune à toutes les pièces (superficie et étage).
* **Notions clés** :
  * Classe abstraite, qui ne peut pas être instanciée directement.
  * Attributs `protected`, accessibles aux classes filles et aux classes du même package.
  * Constructeur appelé par les classes filles avec `super(...)`.

### 2. Chambre.java, Cuisine.java, SalleDeBain.java, Salon.java et WC.java
* **Objectif** : Modéliser les différents types de pièces d'une maison.
* **Notions clés** :
  * Héritage de la classe abstraite `Piece` avec le mot-clé `extends`.
  * Appel du constructeur de la classe mère avec `super(...)`.

### 3. Maison.java
* **Objectif** : Modéliser une maison contenant plusieurs pièces, calculer ses superficies et compter ses pièces.
* **Notions clés** :
  * Polymorphisme : un tableau de type `Piece` contient des pièces de types différents.
  * Agrandissement manuel du tableau à chaque ajout, avec recopie des anciennes pièces.
  * Contrôle des données avant l'ajout : pièce `null`, superficie négative ou étage négatif.
  * Calcul de la superficie totale, par étage et par type de pièce.
  * Vérification du type d'une pièce avec `instanceof`.
  * Proposition en commentaire d'une méthode unique pour tous les types, avec `Class<? extends Piece>`.

## Test

La classe `Maison` est testée par `TestMaison`, dans le dossier `Operations/TestEssaies/fr/diginamic`.
