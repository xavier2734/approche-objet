# Dossier : tri

Ce dossier est consacré au tri d'une liste d'objets en Java (`Casa`, `ComparatorHabitant`, `ComparatorNom`), mettant en pratique les interfaces `Comparable` et `Comparator`.

## Fichiers du dossier

### 1. Casa.java
* **Objectif** : Modéliser une ville avec son nom et son nombre d'habitants, et définir son ordre de tri naturel.
* **Notions clés** :
  * Implémentation de l'interface `Comparable` avec la méthode `compareTo()`, qui trie par nombre d'habitants croissant.
  * Redéfinition de `equals()` et `hashCode()` pour comparer deux villes.
  * Redéfinition de `toString()` pour un affichage au format `Nom (habitants)`.

### 2. ComparatorHabitant.java
* **Objectif** : Trier les villes selon leur nombre d'habitants.
* **Notions clés** :
  * Implémentation de l'interface `Comparator` avec la méthode `compare()`.
  * Comparaison de deux nombres avec `Integer.compare()`.

### 3. ComparatorNom.java
* **Objectif** : Trier les villes par ordre alphabétique.
* **Notions clés** :
  * Implémentation de l'interface `Comparator` avec la méthode `compare()`.
  * Comparaison de deux chaînes de caractères avec `compareTo()`.

### 4. TestCasa.java
* **Objectif** : Classe exécutable qui crée une liste de huit villes et teste les trois tris.
* **Notions clés** :
  * Tri naturel avec `Collections.sort(liste)`, qui utilise `compareTo()`.
  * Tri personnalisé avec `Collections.sort(liste, comparateur)`.
  * Affichage de la liste avant et après chaque tri.
