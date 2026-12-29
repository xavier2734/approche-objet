# Dossier : entites

Ce dossier regroupe les entités Java d'une application bancaire simple : les comptes (`Compte`, `CompteTaux`) et les opérations (`Operation`, `Credit`, `Debit`), mettant en pratique l'héritage, l'abstraction et la redéfinition de méthodes.

## Fichiers du dossier

### 1. Compte.java
* **Objectif** : Modéliser un compte bancaire avec son numéro et son solde.
* **Notions clés** :
  * Encapsulation : attributs privés accessibles uniquement par des getters.
  * Constructeur d'initialisation avec paramètres.
  * Redéfinition de la méthode standard `toString()` pour obtenir une représentation textuelle du compte.

### 2. CompteTaux.java
* **Objectif** : Modéliser un compte rémunéré, c'est-à-dire un compte avec un taux de rémunération.
* **Notions clés** :
  * Héritage de la classe `Compte` avec le mot-clé `extends`.
  * Appel du constructeur de la classe mère avec `super(...)`.
  * Réutilisation de l'affichage de la classe mère avec `super.toString()`.

### 3. Credit.java
* **Objectif** : Modéliser une opération de crédit.
* **Notions clés** :
  * Héritage de la classe abstraite `Operation`.
  * Redéfinition de la méthode `getType()`, qui retourne `CREDIT`.

### 4. Debit.java
* **Objectif** : Modéliser une opération de débit.
* **Notions clés** :
  * Héritage de la classe abstraite `Operation`.
  * Redéfinition de la méthode `getType()`, qui retourne `DEBIT`.

### 5. Operation.java
* **Objectif** : Définir la base commune à toutes les opérations bancaires (date et montant).
* **Notions clés** :
  * Classe abstraite, qui ne peut pas être instanciée directement.
  * Méthode abstraite `getType()`, que chaque classe fille doit redéfinir.
  * Attributs `protected`, accessibles aux classes filles et aux classes du même package.
