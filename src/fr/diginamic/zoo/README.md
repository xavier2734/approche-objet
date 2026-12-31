# Dossier : zoo

Ce dossier modélise un zoo composé de plusieurs zones et de leurs animaux (`Zoo`, `Zone` et ses classes filles, `Animal`), mettant en pratique l'héritage, l'association d'objets et la répartition d'objets selon des conditions.

## Fichiers du dossier

### 1. Animal.java
* **Objectif** : Modéliser un animal avec son nom, sa famille, son espèce, son poids et son alimentation.
* **Notions clés** :
  * Encapsulation : attributs privés accessibles par des getters et modifiables par des setters.
  * Redéfinition de `equals()` et `hashCode()` pour comparer deux animaux.
  * Redéfinition de `toString()` pour obtenir une représentation textuelle de l'animal.

### 2. Aquarium.java, FermeReptiles.java, SavaneAfricaine.java, TerreFauves.java et Voliere.java
* **Objectif** : Modéliser les différentes zones du zoo.
* **Notions clés** :
  * Héritage de la classe `Zone` avec le mot-clé `extends`.
  * Appel du constructeur de la classe mère avec `super(...)`.

### 3. TestZoo.java
* **Objectif** : Classe exécutable qui crée un zoo, y ajoute dix animaux et affiche les résultats.
* **Notions clés** :
  * Instanciation d'objets et ajout direct dans le zoo.
  * Affichage des zones avec leurs animaux et de la nourriture totale nécessaire.

### 4. Zone.java
* **Objectif** : Définir la base commune à toutes les zones (nom et liste d'animaux).
* **Notions clés** :
  * Association d'objets : une `Zone` contient une liste (`ArrayList`) d'`Animal`.
  * Mémo en commentaire sur les notions de base de la POO.

### 5. Zoo.java
* **Objectif** : Modéliser un zoo contenant cinq zones et gérer ses animaux.
* **Notions clés** :
  * Polymorphisme : une liste de type `Zone` contient des zones de types différents.
  * Répartition des animaux dans la bonne zone selon leur espèce et leur alimentation.
  * Calcul de la nourriture totale selon le nombre d'animaux de chaque zone.
