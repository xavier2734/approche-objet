# Dossier : salaire

Ce dossier modélise différents types d'intervenants et le calcul de leur salaire (`Intervenant`, `Salarie`, `Pigiste`), mettant en pratique l'héritage, les classes abstraites et la redéfinition de méthodes.

## Fichiers du dossier

### 1. Intervenant.java
* **Objectif** : Définir la base commune à tous les intervenants (nom et prénom).
* **Notions clés** :
  * Classe abstraite, qui ne peut pas être instanciée directement.
  * Méthodes abstraites `getSalaire()` et `getStatut()`, que chaque classe fille doit redéfinir.
  * Polymorphisme : `afficherDonnees()` utilise le salaire et le statut de la classe fille.

### 2. Salarie.java
* **Objectif** : Modéliser un salarié payé avec un salaire mensuel fixe.
* **Notions clés** :
  * Héritage de la classe abstraite `Intervenant` avec le mot-clé `extends`.
  * Appel du constructeur de la classe mère avec `super(...)`.
  * Redéfinition de `getSalaire()`, qui retourne le salaire mensuel.

### 3. Pigiste.java
* **Objectif** : Modéliser un pigiste payé selon le nombre de jours travaillés.
* **Notions clés** :
  * Héritage de la classe abstraite `Intervenant` avec le mot-clé `extends`.
  * Redéfinition de `getSalaire()`, qui calcule le nombre de jours x le montant journalier.

## Test

Les classes `Salarie` et `Pigiste` sont testées par `TestIntervenant`, dans le dossier `Operations/TestEssaies/fr/diginamic`.
