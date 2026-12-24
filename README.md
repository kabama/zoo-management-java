# Zoo — Gestion d'un parc zoologique en Java

![Java](https://img.shields.io/badge/Java-21-orange)
![IDE](https://img.shields.io/badge/IDE-Eclipse-blue)
![Tests](https://img.shields.io/badge/Tests-JUnit%20Jupiter-green)
![Formation](https://img.shields.io/badge/Formation-CDA%20ENI-blueviolet)

Projet Java évolutif réalisé dans le cadre de la formation Concepteur Développeur d'Applications (CDA) à l'ENI.

## 1. Présentation du projet

Cette application console modélise la gestion d'un parc zoologique : animaux, salariés, adresses, opérations métier et stockage de données en mémoire.

Elle met en pratique :

- la programmation orientée objet en Java ;
- l'héritage et le polymorphisme ;
- l'organisation des classes en couches BO, BLL et DAL ;
- les collections Java ;
- les exceptions personnalisées ;
- les opérations CRUD simulées ;
- les tests JUnit Jupiter sur les objets métier ;
- les démonstrations console via des classes `main()`.

## 2. Contexte de formation et objectifs pédagogiques

Projet développé progressivement au rythme de la formation CDA à l'ENI, il consolide les fondamentaux Java avant l'étude de technologies plus avancées.

À ce stade, il permet de travailler :

- la représentation des données métier avec des classes et une énumération ;
- la séparation des responsabilités entre plusieurs couches ;
- la validation des données dans la couche métier ;
- la gestion des erreurs entre les couches ;
- les tests unitaires sur les objets métier ;
- le suivi des sources avec Git.

## 3. Fonctionnalités disponibles

### Gestion des animaux

- création d'un animal avec son nom, son sexe et son type ;
- insertion, modification, recherche, liste et suppression ;
- attribution d'identifiants par le DAO simulé ;
- validation du nom obligatoire et du type obligatoire à l'ajout ;
- validation de l'identifiant avant une modification ou une suppression ;
- calcul de la proportion de femelles.

### Gestion des salariés

- création d'un soignant avec une spécialité animale ;
- création d'un gardien avec l'information de garde de nuit ;
- association d'une adresse à chaque salarié ;
- insertion, modification, recherche, liste et suppression ;
- validation du nom, du prénom et du salaire ;
- calcul de la masse salariale ;
- calcul du salaire moyen.

### Règles de validation actuelles

| Élément | Règle vérifiée |
|---|---|
| Animal | Nom non vide et type obligatoire |
| Soignant | Nom et prénom obligatoires, salaire fini supérieur ou égal à 1000 |
| Gardien | Nom et prénom obligatoires, salaire fini supérieur ou égal à 1000 |
| Suppression | Objet non nul et identifiant strictement positif |
| Mise à jour | Objet valide, identifiant strictement positif |

## 4. Technologies et environnement

| Élément | Technologie utilisée |
|---|---|
| Langage | Java 21 |
| IDE | Eclipse IDE |
| Tests | JUnit Jupiter |
| Gestion des sources | Git |
| Hébergement | GitHub |
| Stockage | Collections Java en mémoire |

Le projet Eclipse utilise `JavaSE-21` comme environnement d'exécution. JUnit Jupiter est disponible via le conteneur JUnit configuré dans `.classpath`.

## 5. Architecture multicouche BO / BLL / DAL

### Architecture multicouche

```mermaid
flowchart TD
    DEMO_BLL[Tests BLL main]
    DEMO_DAL[Tests DAL main]
    JUNIT[Tests JUnit BO]
    BO[BO
Objets métier]
    BLL[BLL
Règles métier]
    DAL[DAL
DAOs simulés]

    DEMO_BLL --> BLL
    DEMO_DAL --> DAL
    JUNIT --> BO
    BLL --> BO
    BLL --> DAL
    DAL --> BO
```

Les démonstrations BLL passent par les managers, puis éventuellement vers les DAOs. Les démonstrations DAL accèdent directement aux DAOs simulés. Les tests JUnit présents vérifient principalement les objets métier du package BO.

### Diagramme de classes UML

```mermaid
classDiagram
    class Animal {
        -int id
        -String nom
        -boolean estFemelle
        -TypeAnimal type
    }

    class Salarie {
        <<abstract>>
        -int id
        -String nom
        -String prenom
        -double salaire
        -Adresse adresse
    }

    class Gardien {
        -boolean gardienDeNuit
    }

    class Soignant {
        -TypeAnimal specialite
    }

    class Adresse {
        -int id
        -String numero
        -String rue
        -String ville
        -String codePostal
    }

    class TypeAnimal {
        <<enumeration>>
        LION
        GIRAFE
        SINGE
        ELEPHANT
    }

    Salarie <|-- Gardien
    Salarie <|-- Soignant
    Salarie --> Adresse : adresse
    Animal --> TypeAnimal : type
    Soignant --> TypeAnimal : specialite
```

`Salarie` est la classe abstraite commune aux gardiens et aux soignants. Elle peut être associée à une adresse, chaque soignant possède une spécialité et chaque animal possède un type issus de l'énumération `TypeAnimal`.

| Couche | Responsabilité | Principaux éléments |
|---|---|---|
| BO | Modèle métier | `Animal`, `Salarie`, `Soignant`, `Gardien`, `Adresse`, `TypeAnimal` |
| BLL | Validation et calcul métier | `AnimalManager`, `SalarieManager`, `BLLException` |
| DAL | Données simulées et accès mémoire | `AnimalDaoMock`, `SalarieDaoMock`, `DALException` |
| Test | Vérification des objets BO et démonstration console | Classes JUnit du package BO et classes `main()` |

Les managers déclarent une dépendance vers les DAOs simulés. Les DAOs utilisent les objets du package BO. Les classes JUnit présentes vérifient directement les objets BO.

## 6. Arborescence du projet

```text
zoo/
├── src/
│   └── fr/eni/zoo/
│       ├── bo/
│       │   ├── Adresse.java
│       │   ├── Animal.java
│       │   ├── Gardien.java
│       │   ├── Salarie.java
│       │   ├── Soignant.java
│       │   └── TypeAnimal.java
│       ├── bll/
│       │   ├── AnimalManager.java
│       │   ├── BLLException.java
│       │   └── SalarieManager.java
│       └── dal/
│           ├── AnimalDaoMock.java
│           ├── SalarieDaoMock.java
│           └── DALException.java
├── test/
│   └── fr/eni/zoo/
│       ├── bo/
│       │   ├── TestAnimal.java
│       │   ├── TestBO.java
│       │   └── TestSalarie.java
│       ├── bll/
│       │   ├── TestAnimalBll.java
│       │   └── TestSalarieBll.java
│       └── dal/
│           └── TestAnimalDao.java
├── .classpath
├── .project
├── .gitignore
└── README.md
```

## 7. Compétences techniques mises en pratique

- classes Java, constructeurs, getters et setters ;
- classe abstraite `Salarie` et classes spécialisées `Soignant` et `Gardien` ;
- héritage, surcharge de constructeurs et polymorphisme ;
- énumération `TypeAnimal` ;
- listes Java et opérations sur les collections ;
- flux Java pour calculer la proportion de femelles ;
- exceptions métier et exceptions de stockage ;
- copie des objets pour limiter les modifications directes des données mémoire ;
- opérations CRUD simulées ;
- tests JUnit Jupiter sur les objets BO ;
- utilisation d'Eclipse, Git et GitHub dans un projet Java.

## 8. Choix de conception et justifications

### Séparation BO / BLL / DAL

La séparation distingue :

- les objets métier ;
- les règles de gestion ;
- l'accès aux données simulées.

Les managers centralisent les validations et transforment les exceptions du DAO en erreurs métier compréhensibles.

### Stockage simulé

Les classes `*DaoMock` utilisent des `ArrayList` pour pratiquer les opérations CRUD sans base de données ni technologie externe.

### Copie des objets

Les recherches, les listes et les insertions utilisent des copies afin d'éviter qu'une modification extérieure modifie directement l'objet stocké dans le DAO.

### Exceptions personnalisées

`BLLException` représente une erreur métier ou de coordination avec le DAL. `DALException` représente une erreur lors d'une opération de stockage simulé.

## 9. Installation et exécution dans Eclipse

### Prérequis

- JDK 21 installé ;
- Eclipse configuré avec JavaSE-21 ;
- Git optionnel pour récupérer ou suivre le projet.

### Importer le projet

1. Ouvrir Eclipse.
2. Choisir **File > Import > Existing Projects into Workspace**.
3. Sélectionner le dossier racine `zoo`.
4. Vérifier que le projet utilise Java 21 comme JRE d'exécution.

### Exécuter les démonstrations

Dans Eclipse :

1. ouvrir une classe située dans `test` ;
2. cliquer droit sur la classe ;
3. choisir **Run As > Java Application**.

Démonstrations disponibles :

- `TestAnimalDao` : CRUD simulé des animaux ;
- `TestAnimalBll` : validations, CRUD et proportion de femelles ;
- `TestSalarieBll` : validations, CRUD, masse salariale et salaire moyen.

### Exécuter les tests JUnit

Les tests JUnit se trouvent dans le package `test/fr/eni/zoo/bo`.

Dans Eclipse :

1. ouvrir `TestAnimal`, `TestBO` ou `TestSalarie` ;
2. cliquer droit sur la classe ;
3. choisir **Run As > JUnit Test**.

L'existence de ces tests ne constitue pas, à elle seule, une preuve de leur exécution. Aucun résultat d'exécution n'est annoncé sans rapport de test disponible.

## 10. Tests et démonstrations existants

### Tests JUnit Jupiter

Le package BO contient neuf méthodes annotées `@Test` :

| Classe | Nombre de tests | Sujet |
|---|---:|---|
| `TestAnimal` | 2 | Constructeurs et propriétés |
| `TestBO` | 3 | Animaux, adresses et polymorphisme |
| `TestSalarie` | 4 | Constructeurs des soignants et gardiens |

Ces tests vérifient les propriétés des objets, les types obtenus par polymorphisme et certaines représentations textuelles.

### Démonstrations `main()`

| Classe | Scénario |
|---|---|
| `TestAnimalDao` | CRUD simulé des animaux |
| `TestAnimalBll` | Validations, CRUD et proportion de femelles |
| `TestSalarieBll` | Validations, CRUD, masse salariale et salaire moyen |

Les classes `main()` sont des démonstrations console. Elles ne remplacent pas une suite JUnit automatique.

## 11. Limites actuelles

- les données sont conservées uniquement en mémoire pendant l'exécution ;
- les DAOs sont des simulations sans persistance ;
- aucune base de données relationnelle n'est utilisée ;
- les tests JUnit disponibles couvrent principalement le package BO ;
- aucune couverture complète des managers BLL ou des DAOs n'est annoncée ;
- aucune interface graphique ou API n'est implémentée ;
- les programmes sont exécutés depuis Eclipse par classes `main()` ou tests JUnit.

## 12. Progression pédagogique

La progression actuelle couvre :

- les classes métier et les constructeurs ;
- l'héritage, le polymorphisme et les exceptions ;
- les collections Java ;
- les règles de gestion dans une couche BLL ;
- les DAOs simulés dans une couche DAL ;
- les premiers tests JUnit Jupiter ;
- la documentation professionnelle d'un projet Java.

Les évolutions suivantes seront intégrées progressivement lorsque les chapitres correspondants auront été étudiés.

## 13. Auteur

**Mamady Arafan KABA**

Concepteur Développeur d'Applications en formation à l'ENI

[GitHub — kabama](https://github.com/kabama)