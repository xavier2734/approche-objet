# Dossier : banque

Ce dossier contient les classes exécutables servant à tester les entités bancaires du sous-dossier `entites` (`Compte`, `CompteTaux`, `Operation`, `Credit` et `Debit`), mettant en pratique le polymorphisme et le parcours de tableaux d'objets.

## Sous-dossier

* **entites** : contient les classes représentant les comptes et les opérations bancaires (voir son propre README).

## Fichiers du dossier

### 1. TestOperation.java
* **Objectif** : Afficher un ensemble d'opérations bancaires et calculer leur montant total.
* **Notions clés** :
  * Polymorphisme : un tableau de type `Operation` contient des objets `Credit` et `Debit`.
  * Parcours du tableau avec une boucle `for-each`.
  * Appel de `getType()`, dont la version exécutée dépend de la classe réelle de l'objet.
  * Calcul du total : les crédits sont ajoutés et les débits sont soustraits.

### 2. testBanque.java
* **Objectif** : Créer des comptes bancaires et afficher leur contenu.
* **Notions clés** :
  * Polymorphisme : un tableau de type `Compte` contient un `Compte` et un `CompteTaux`.
  * Instanciation d'objets et stockage dans un tableau de taille fixe.
  * Affichage avec la méthode `toString()` redéfinie dans chaque classe.
  * Mémo de révision sur le fonctionnement de la boucle `for-each`.
