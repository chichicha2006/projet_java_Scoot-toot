# Système de Gestion de Location de Scooters

Une application Java complète pour gérer la location, le retour et les statistiques de scooters électriques. Le projet utilise une architecture MVC (Model-View-Controller).

## Fonctionnalités

- **Gestion des clients** : Ajouter, consulter et gérer les clients du parc
- **Gestion des scooters** : Ajouter et suivre la disponibilité des scooters
- **Locations** : Créer et gérer les locations de scooters
- **Retours** : Enregistrer les retours de scooters et les éventuels dégâts
- **Statistiques** : Consulter des statistiques d'utilisation et de rentabilité



### Structure du projet

```
projet_poo_pix/
├── src/
│   ├── Controller/
│   │   ├── AccueilController.java
│   │   ├── ClientController.java
│   │   ├── LocationController.java
│   │   ├── ParcController.java
│   │   ├── RetourController.java
│   │   └── ScooterController.java
│   ├── Model/
│   │   ├── ClientModel.java
│   │   ├── LocationModel.java
│   │   ├── ParcModel.java
│   │   ├── RetourModel.java
│   │   └── ScooterModel.java
│   └── Vue/
│       ├── AccueilVue.java
│       ├── ClientVue.java
│       ├── LocationVue.java
│       ├── MainVue.java
│       ├── ParcVue.java
│       ├── RetourVue.java
│       └── ScooterVue.java
└── bin/
```

### Pattern MVC

- **Model** : Classes de données représentant les entités (Client, Scooter, Location, etc.)
- **View** : Interfaces graphiques Swing pour l'interaction utilisateur
- **Controller** : Gestion de la logique métier et des événements utilisateur

##  Démarrage

### Prérequis

- Java JDK 8 ou supérieur
- Un IDE Java (Eclipse, IntelliJ IDEA, NetBeans) ou un compilateur Java

### Installation

1. Clonez le repository
```bash
git clone https://github.com/votre-username/projet_poo_pix.git
cd projet_poo_pix
```

2. Compilez le projet
```bash
javac -d bin src/**/*.java
```

3. Lancez l'application
```bash
java -cp bin Vue.MainVue
```

## Utilisation

### Écran d'accueil
L'application démarre avec un écran d'accueil offrant les options suivantes :
- **Locations** : Créer une nouvelle location
- **Retours** : Enregistrer un retour de scooter
- **Statistiques** : Voir les statistiques du parc
- **Saisie de Parc** : Gérer le parc de scooters
- **Quitter** : Fermer l'application

### Gestion des clients et scooters
L'application initialise automatiquement :
- 100 clients de test avec des informations générées
- 100 scooters de test avec différents modèles et états

## Modèles de données

### ClientModel
- ID client
- Nom et prénom
- Date de naissance
- Email
- Type de permis
- Historique des locations

### ScooterModel
- ID scooter
- Modèle
- État de disponibilité
- Kilométrage
- Prix journalier
- État d'usure

### LocationModel
- Client
- Scooter
- Date et heure de début
- Durée de la location
- Prix total

### RetourModel
- Suivi du retour de scooter
- Enregistrement des dégâts
- Frais supplémentaires

---

**Note** : Ce projet est une démonstration d'une application de gestion de flotte utilisant les principes de la programmation orientée objet en Java.
