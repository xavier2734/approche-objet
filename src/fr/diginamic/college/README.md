# Dossier : college

Ce dossier modélise un collège composé de classes, d'élèves et de notes (`College`, `Classe`, `Eleve`, `Note`), mettant en pratique l'association d'objets en cascade, les listes et le calcul de moyennes.

## Fichiers du dossier

### 1. Classe.java
* **Objectif** : Modéliser une classe scolaire contenant une liste d'élèves.
* **Notions clés** :
  * Association d'objets : une `Classe` contient une liste (`ArrayList`) d'`Eleve`.
  * Recherche d'un élève par son nom et son prénom, avec retour de `null` s'il n'existe pas.
  * Surcharge de méthode : `calculerMoyenne()` pour la moyenne générale et `calculerMoyenne(String matiere)` pour une matière.

### 2. College.java
* **Objectif** : Modéliser un collège contenant plusieurs classes.
* **Notions clés** :
  * Association d'objets : un `College` contient une liste (`ArrayList`) de `Classe`.
  * Recherche d'une classe par son nom.
  * Schéma en commentaire de l'organisation : collège, classes, élèves, notes.

### 3. Eleve.java
* **Objectif** : Modéliser un élève avec son nom, son prénom et ses notes.
* **Notions clés** :
  * Association d'objets : un `Eleve` contient une liste (`ArrayList`) de `Note`.
  * Calcul de la moyenne générale ou par matière.
  * Opérateur ternaire (`? :`) pour éviter une division par zéro quand il n'y a aucune note.

### 4. Note.java
* **Objectif** : Modéliser une note avec sa valeur et sa matière.
* **Notions clés** :
  * Encapsulation : attributs privés accessibles uniquement par des getters.
  * Constructeur d'initialisation avec paramètres.

### 5. TestCollege.java
* **Objectif** : Classe exécutable qui crée un collège, une classe et un élève avec ses notes, puis affiche les moyennes.
* **Notions clés** :
  * Instanciation et liaison de plusieurs objets entre eux.
  * Affichage de la moyenne générale de la classe et de sa moyenne en maths.
