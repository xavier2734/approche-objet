# approche-objet

Ce projet regroupe mes exercices de programmation orientée objet (POO) en Java, réalisés pendant ma formation chez Diginamic. Chaque dossier traite d'une notion et possède son propre README.

## Notions abordées

* Classes, objets, constructeurs et encapsulation
* Héritage, classes abstraites, interfaces et polymorphisme
* Énumérations
* Collections : listes et maps
* Tri avec `Comparable` et `Comparator`
* Chaînes de caractères et dates
* Lecture et écriture de fichiers CSV
* Conversion d'un objet en JSON

## Applications

| Dossier | Contenu |
|---|---|
| [CalculateurDevis](src/fr/diginamic/CalculateurDevis) | Menu en console pour saisir une commande et calculer son total HT |
| [banque](src/fr/diginamic/banque) | Comptes bancaires et opérations de crédit et de débit |
| [college](src/fr/diginamic/college) | Classes, élèves, notes et calcul de moyennes |
| [entreprise](src/fr/diginamic/entreprise) | Employés, somme des salaires et recherches |
| [maison](src/fr/diginamic/maison) | Pièces d'une maison et calcul des superficies |
| [recensement](src/fr/diginamic/recensement) | Extraction d'informations d'un fichier de recensement |
| [salaire](src/fr/diginamic/salaire) | Calcul du salaire selon le type d'intervenant |
| [zoo](src/fr/diginamic/zoo) | Répartition des animaux par zone et calcul de la nourriture |

## Exercices par notion

| Dossier | Contenu |
|---|---|
| [entites](src/entites) et [entites2](src/entites2) | Premières classes : adresse postale et personne |
| [Operations](src/fr/diginamic/Operations) | Moyenne, opérations de base et gestion d'un théâtre |
| [entites1](src/fr/diginamic/Operations/entites1) | Classe simple représentant un salarié |
| [TestEssaies](src/fr/diginamic/Operations/TestEssaies/fr/diginamic) | Classes de test des dossiers Operations, maison et salaire |
| [chaine](src/fr/diginamic/chaine) | Comparaison des performances de `StringBuilder` et `String` |
| [chaines](src/fr/diginamic/chaines) | Principales méthodes de la classe `String` |
| [dates](src/dates) | Manipulation et formatage des dates |
| [fichier](src/fichier) | Lecture, filtrage et écriture de fichiers CSV |
| [gson](src/gson) | Conversion d'un objet Java en JSON |
| [listes](src/listes) | Utilisation des `ArrayList` |
| [maps](src/maps) | Utilisation des `HashMap` |
| [testenumeration](src/fr/diginamic/testenumeration) | Création et utilisation d'énumérations |
| [TpEquals](src/TpEquals) | Comparaison d'objets avec `equals()` |
| [TpInterfaces](src/TpInterfaces) | Création et utilisation d'interfaces |
| [tri](src/tri) | Tri d'une liste d'objets |
| [utils](src/utils) | Méthodes statiques de la classe `Integer` |

## Lancer le projet

**Prérequis :** Java 21 avec les fonctionnalités en préversion (preview) activées, IntelliJ IDEA et la bibliothèque Gson 2.13.2.

1. Cloner le dépôt et ouvrir le dossier `approche-objet` dans IntelliJ IDEA.
2. Ajouter le fichier `gson-2.13.2.jar` aux bibliothèques du projet (**File** → **Project Structure** → **Libraries**).
3. Ouvrir une classe contenant une méthode `main` et cliquer sur le triangle vert.

Les fichiers `recensement.csv` et `recensement25k.csv` doivent rester à la racine du projet.

## Auteur

[xavier2734](https://github.com/xavier2734)
