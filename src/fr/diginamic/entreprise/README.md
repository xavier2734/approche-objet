# Dossier : entreprise

Ce dossier modélise une entreprise et ses employés (`Entreprise`, `Employe`), mettant en pratique l'association d'objets, les listes et les méthodes de recherche.

## Fichiers du dossier

### 1. Employe.java
* **Objectif** : Modéliser un employé avec ses attributs caractéristiques (nom, prénom, salaire).
* **Notions clés** :
  * Encapsulation : attributs privés accessibles par des getters et modifiables par des setters.
  * Constructeur d'initialisation avec paramètres.
  * Redéfinition de la méthode standard `toString()` pour obtenir une représentation textuelle de l'employé.

### 2. Entreprise.java
* **Objectif** : Modéliser une entreprise contenant une liste d'employés.
* **Notions clés** :
  * Association d'objets : une `Entreprise` contient une liste (`ArrayList`) d'`Employe`.
  * Calcul de la somme des salaires par parcours de la liste avec une boucle `for`.
  * Recherche d'un employé par son nom, avec retour de `null` s'il n'existe pas.
  * Recherche des employés dont le salaire est compris entre un minimum et un maximum.

### 3. TestEntreprise.java
* **Objectif** : Classe exécutable qui crée une entreprise avec quatre employés et teste ses méthodes.
* **Notions clés** :
  * Instanciation d'objets et ajout direct dans la liste de l'entreprise.
  * Vérification du résultat (`null`) avant d'afficher l'employé trouvé.
  * Parcours et affichage de la liste retournée par la recherche par salaire.
