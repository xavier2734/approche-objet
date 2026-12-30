# Dossier : recensement

Ce dossier exploite les données d'un fichier de recensement au format CSV pour en extraire des informations sur les villes, les départements et les régions, mettant en pratique la lecture de fichiers, les listes d'objets et le filtrage de données.

## Fichiers du dossier

### 1. Departement.java
* **Objectif** : Modéliser un département avec son code et la liste de ses villes.
* **Notions clés** :
  * Association d'objets : un `Departement` contient une liste (`ArrayList`) de `Ville`.
  * Importation d'une classe issue d'un autre package (`fichier.Ville`).
  * Calcul de la population totale par parcours de la liste des villes.

### 2. ExtractionRecensement.java
* **Objectif** : Classe exécutable qui affiche des informations extraites du recensement.
* **Notions clés** :
  * Affichage des villes de plus de 100 000 habitants.
  * Affichage des villes du département 34 de plus de 10 000 habitants, en combinant deux conditions avec `&&`.
  * Calcul de la population totale du département 34 et de la région Occitanie.

### 3. RecensementService.java
* **Objectif** : Charger les villes à partir du fichier `recensement.csv`.
* **Notions clés** :
  * Méthode statique `chargerFichier()`, utilisable sans créer d'objet.
  * Lecture du fichier avec `Files.readAllLines()` et un chemin relatif.
  * Découpage de chaque ligne avec `split(";")` et conversion de la population en nombre.
  * Gestion de l'erreur de lecture avec `try / catch`.

## Prérequis

Le fichier `recensement.csv` doit se trouver à la racine du projet.
