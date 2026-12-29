# Dossier : Operations

Ce dossier regroupe trois classes Java indépendantes (`CalculMoyenne`, `Operations` et `Theatre`), mettant en pratique les tableaux, les méthodes statiques, les conditions et l'encapsulation. Elles sont testées par les classes du dossier `TestEssaies`.

## Fichiers du dossier

### 1. CalculMoyenne.java
* **Objectif** : Calculer la moyenne d'une série de nombres ajoutés un par un.
* **Notions clés** :
  * Stockage des valeurs dans un tableau de `double`.
  * Agrandissement du tableau à chaque ajout avec `Arrays.copyOf()`.
  * Calcul de la somme avec une boucle `for-each`.
  * Gestion du tableau vide pour éviter une division par zéro.

### 2. Operations.java
* **Objectif** : Effectuer les quatre opérations de base sur deux nombres.
* **Notions clés** :
  * Méthode statique `calcul()`, utilisable sans créer d'objet.
  * Choix de l'opération avec un paramètre de type `char` et des conditions `if`.

### 3. Theatre.java
* **Objectif** : Modéliser un théâtre qui inscrit des clients dans la limite de sa capacité.
* **Notions clés** :
  * Encapsulation : attributs privés accessibles uniquement par des getters.
  * Constructeur d'initialisation avec paramètres.
  * Vérification de la capacité maximale avant chaque inscription.
  * Mise à jour du nombre de clients et de la recette totale.
