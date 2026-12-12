# Restaurant : projet Java orienté objet

Application de gestion d'un restaurant développée en Java, étape par étape (5 étapes).

## Fonctionnalités

- Ingrédients (libellé, prix unitaire) et plats (forfait, catégorie, ingrédients) avec un **prix calculé** : somme des prix unitaires des ingrédients et du forfait
- Menus à la carte : plat principal obligatoire, entrée et dessert optionnels
- Commandes à emporter (nom, adresse et téléphone du client) avec **ligne la moins chère offerte** à partir de trois lignes
- Recette du jour, calculée sur des éléments facturés quelconques grâce à l'interface `IBillable`
- Dégustations de vin et de champagne, ajoutées sans modifier la classe `Recette`

## Notions objet mises en pratique

- Encapsulation (`private`, getters et setters, validation dans les setters)
- Énumération (`Category`)
- Interface et polymorphisme (`IBillable` implémentée par `Menu`, `Commande` et `Degustation`)
- Collections protégées (`Collections.unmodifiableList`)
- Exceptions (`IllegalArgumentException` pour les valeurs invalides)
- Tests unitaires avec JUnit
- Organisation en packages et en module Java (`module-info.java`)

## Structure

```
src/
  module-info.java
  restaurant/model/   Ingredient, Plat, Category, Menu, LigneDeCommande,
                      Commande, IBillable, Recette, Degustation
  restaurant/app/     Main_Step1 à Main_Step5 (tests "humains" de chaque étape)
  restaurant/test/    tests unitaires JUnit de chaque classe du modèle
```

## Prérequis

- JDK 25
- Eclipse IDE for Java Developers (JUnit inclus)

## Utilisation

1. Importer le projet dans Eclipse : `File > Import > Existing Projects into Workspace`
2. Lancer un scénario de démonstration : clic droit sur `Main_StepX.java` puis `Run As > Java Application`
3. Lancer les tests : clic droit sur le package `restaurant.test` puis `Run As > JUnit Test`

## Auteur

Silamakha DRAME, année 2026-2027