# Dossier : chaine

Ce dossier contient une classe exécutable (`TestStringBuilder`) qui compare les performances de deux façons de construire une longue chaîne de caractères en Java, mettant en pratique la manipulation de chaînes et la mesure du temps d'exécution.

## Fichiers du dossier

### 1. TestStringBuilder.java
* **Objectif** : Comparer le temps nécessaire pour assembler les nombres de 1 à 100000 avec `StringBuilder` et avec l'opérateur `+`.
* **Notions clés** :
  * Construction d'une chaîne avec `StringBuilder` et sa méthode `append()`.
  * Concaténation de `String` avec l'opérateur `+` dans une boucle `for`.
  * Mesure du temps d'exécution en millisecondes avec `System.currentTimeMillis()`.
  * Différence de performance : une `String` n'est pas modifiable, donc chaque `+` crée une nouvelle chaîne, alors que `StringBuilder` complète la même.
