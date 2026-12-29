# Dossier : TestEssaies

Ce dossier regroupe des classes exécutables servant à tester les classes développées dans d'autres packages du projet (`salaire`, `maison` et `Operations`), mettant en pratique l'instanciation d'objets, l'appel de méthodes et la vérification des résultats dans la console.

## Fichiers du dossier

### 1. TestIntervenant.java
* **Objectif** : Tester les classes `Salarie` et `Pigiste`.
* **Notions clés** :
  * Importation de classes issues d'un autre package (`fr.diginamic.salaire`).
  * Instanciation d'objets avec des constructeurs aux paramètres différents.
  * Affichage du salaire avec `getSalaire()` et des données complètes avec `afficherDonnees()`.

### 2. TestMaison.java
* **Objectif** : Tester la classe `Maison` en lui ajoutant différentes pièces.
* **Notions clés** :
  * Ajout de pièces de types différents (`Chambre`, `Cuisine`, `Salon`, `SalleDeBain`, `WC`) avec une seule méthode `ajouterPiece()`.
  * Affichage des superficies (totale, par étage, des chambres) et du nombre de chambres.
  * Test de cas invalides : pièce `null`, superficie négative et étage négatif.

### 3. TestMoyenne.java
* **Objectif** : Tester la classe `CalculMoyenne` avec deux séries de valeurs.
* **Notions clés** :
  * Création de deux objets indépendants, chacun avec ses propres valeurs.
  * Ajout de valeurs entières et décimales avec `ajout()`, puis calcul de la moyenne avec `calcul()`.

### 4. TestOperations.java
* **Objectif** : Tester les quatre opérations de base de la classe `Operations`.
* **Notions clés** :
  * Appel d'une méthode statique (`Operations.calcul()`) sans créer d'objet.
  * Choix de l'opération avec un paramètre représentant l'opérateur (`+`, `-`, `*`, `/`).

### 5. TestTheatre.java
* **Objectif** : Tester la classe `Theatre` avec plusieurs réservations.
* **Notions clés** :
  * Inscription de clients avec `inscrire()`.
  * Test d'un cas limite : une réservation qui dépasse la capacité maximale.
  * Affichage du nombre total de clients et de la recette totale.
