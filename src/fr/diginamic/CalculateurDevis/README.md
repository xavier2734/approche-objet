# Dossier : CalculateurDevis

Ce dossier est dédié à la création d'un calculateur de devis en console. Il permet de saisir une commande, de gérer ses lignes (`LigneCommande`) et de calculer son montant total HT (`Commande`), mettant en pratique l'association d'objets et l'interaction avec l'utilisateur.

## Fichiers du dossier

### 1. Commande.java
* **Objectif** : Modéliser une commande identifiée par un numéro et composée de plusieurs lignes.
* **Notions clés** :
  * Association d'objets : une `Commande` contient une liste (`ArrayList`) de `LigneCommande`.
  * Méthodes d'ajout et de suppression de lignes, avec vérification de l'indice avant suppression.
  * Calcul du montant total HT par parcours de la liste avec une boucle `for-each`.
  * Affichage du détail de la commande avec l'indice de chaque ligne.

### 2. LigneCommande.java
* **Objectif** : Modéliser une ligne de commande avec ses attributs caractéristiques (nom, quantité, prix unitaire HT).
* **Notions clés** :
  * Encapsulation : attributs privés accessibles uniquement par des getters.
  * Constructeur d'initialisation avec paramètres.
  * Méthode de calcul du total HT de la ligne (quantité x prix unitaire HT).
  * Redéfinition de la méthode standard `toString()` pour obtenir une représentation textuelle de la ligne.

### 3. TestCalculateur.java
* **Objectif** : Classe exécutable proposant un menu interactif dans la console pour saisir, modifier et afficher une commande.
* **Notions clés** :
  * Lecture des saisies de l'utilisateur avec la classe `Scanner`.
  * Menu répété avec une boucle `while` et des conditions `if / else if / else`.
  * Découpage du code : `main()` gère le menu principal et `menuCommande()` gère les lignes de la commande.
  * Vérification de l'existence d'une commande (`null`) avant de la modifier ou de l'afficher.
