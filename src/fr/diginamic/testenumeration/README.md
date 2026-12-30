# Dossier : testenumeration

Ce dossier est consacré aux énumérations en Java (`Saison`, `Continent`), mettant en pratique leur création avec des attributs, leur parcours et leur utilisation dans une autre classe (`Commune`).

## Fichiers du dossier

### 1. Commune.java
* **Objectif** : Modéliser une commune avec son nom, son nombre d'habitants et son continent.
* **Notions clés** :
  * Utilisation d'une énumération (`Continent`) comme type d'attribut.
  * Redéfinition de la méthode standard `toString()`, qui affiche le libellé du continent.

### 2. Continent.java
* **Objectif** : Définir la liste fixe des continents avec leur libellé.
* **Notions clés** :
  * Création d'une énumération avec le mot-clé `enum`.
  * Ajout d'un attribut, d'un constructeur et d'un getter à une énumération.

### 3. Saison.java
* **Objectif** : Définir les quatre saisons avec leur nom et leur numéro d'ordre.
* **Notions clés** :
  * Énumération avec plusieurs attributs et un constructeur privé.
  * Méthode statique `getSaisonParNumero()` pour retrouver une saison à partir de son numéro.

### 4. TestContinentAvecEnum.java
* **Objectif** : Classe exécutable qui crée une liste de communes et les affiche avec leur continent.
* **Notions clés** :
  * Utilisation des valeurs d'une énumération (`Continent.EUROPE`, `Continent.ASIE`...).
  * Parcours d'une liste (`ArrayList`) avec une boucle `for-each`.

### 5. TestEnumeration.java
* **Objectif** : Classe exécutable qui teste l'énumération `Saison`.
* **Notions clés** :
  * Parcours de toutes les valeurs avec `values()`.
  * Recherche d'une valeur à partir de son nom avec `valueOf()`.
  * Recherche d'une valeur à partir de son numéro avec `getSaisonParNumero()`.
