# 🏦 SimpleCash - Système de Gestion Bancaire

[![Architecture](https://img.shields.io/badge/Architecture-Hexagonale-blue.svg)](ARCHITECTURE_HEXAGONALE.md)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-green.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Application de gestion bancaire développée avec **Spring Boot** et suivant les principes de l'**architecture hexagonale** (Ports & Adapters).

## 🎯 Architecture

Ce projet implémente une **architecture hexagonale pure** avec :

- 🔵 **Domaine** : Logique métier indépendante (POJO)
- 🟢 **Application** : Services applicatifs (Use Cases)
- 🟡 **Infrastructure** : Adaptateurs (REST, JPA)

```
domain/          → Cœur métier (indépendant)
application/     → Orchestration (Use Cases)
infrastructure/  → Détails techniques (REST, BDD)
```

📖 **[Documentation complète de l'architecture](ARCHITECTURE_HEXAGONALE.md)**  
📖 **[Guide de la transformation](ARCHITECTURE_PURE_HEXAGONALE.md)**

## 🚀 Démarrage Rapide

### Prérequis
- Java 17+
- Maven 3.8+

### Lancer l'application
```bash
mvn spring-boot:run
```

L'application démarre sur **http://localhost:8080**

## 📍 API Endpoints

### 👥 Clients
```http
POST   /api/clients              # Créer un client
GET    /api/clients              # Lister tous les clients
GET    /api/clients/{id}         # Obtenir un client
PUT    /api/clients/{id}         # Mettre à jour un client
DELETE /api/clients/{id}         # Supprimer un client
```

### 👔 Conseillers
```http
POST   /api/conseillers          # Créer un conseiller
GET    /api/conseillers          # Lister tous les conseillers
```

### 💸 Opérations
```http
POST   /api/operations/virements # Effectuer un virement
```

### 💳 Crédits
```http
GET    /api/credits/simuler      # Simuler un crédit
```

## 📊 Exemples d'Utilisation

### Créer un client
```bash
curl -X POST http://localhost:8080/api/clients \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Dupont",
    "prenom": "Jean",
    "adresse": "10 rue de Paris",
    "ville": "Lyon",
    "telephone": "0612345678",
    "conseillerId": 1
  }'
```

### Effectuer un virement
```bash
curl -X POST http://localhost:8080/api/operations/virements \
  -H "Content-Type: application/json" \
  -d '{
    "idCompteSource": 100,
    "idCompteDestination": 200,
    "montant": 50.0
  }'
```

### Simuler un crédit
```bash
curl "http://localhost:8080/api/credits/simuler?montant=10000&tauxAnnuel=3.5&dureeMois=36"
```

## 🏗️ Structure du Projet

```
src/main/java/
├── domain/                           # 🔵 Cœur Métier
│   ├── model/                        # Entités métier (POJO)
│   └── port/
│       ├── in/                       # Use Cases (interfaces)
│       └── out/                      # Repository Ports
│
├── application/                      # 🟢 Application
│   └── service/                      # Implémentation des Use Cases
│
└── infrastructure/                   # 🟡 Infrastructure
    └── adapter/
        ├── in/web/                   # Controllers REST
        └── out/persistence/          # JPA Repositories
```

## 🎯 Fonctionnalités

### Gestion des Clients
- ✅ Création, modification, suppression de clients
- ✅ Attribution à un conseiller (max 10 clients par conseiller)
- ✅ Gestion des comptes et cartes bancaires

### Gestion des Comptes
- ✅ Comptes courants (avec découvert autorisé)
- ✅ Comptes épargne (avec taux de rémunération)
- ✅ Virements entre comptes

### Gestion des Conseillers
- ✅ Création de conseillers
- ✅ Limitation à 10 clients maximum par conseiller

### Opérations Bancaires
- ✅ Virements avec validation du solde
- ✅ Prise en compte du découvert autorisé
- ✅ Logging automatique (AOP)

### Simulation de Crédit
- ✅ Calcul de mensualités
- ✅ Formule financière standard

## 🧪 Tests

```bash
# Exécuter tous les tests
mvn test

# Compilation
mvn clean compile
```

## 📦 Technologies

- **Java 17** - Langage de programmation
- **Spring Boot 4.0** - Framework principal
- **Spring Data JPA** - Persistance
- **H2 Database** - Base de données en mémoire
- **Hibernate** - ORM
- **Lombok** - Réduction du boilerplate
- **AspectJ** - Programmation orientée aspect
- **Maven** - Gestion des dépendances

## 🎨 Principes Architecturaux

### Architecture Hexagonale
- **Indépendance du domaine** : Le cœur métier ne dépend d'aucune technologie
- **Ports & Adapters** : Séparation claire entre logique et infrastructure
- **Testabilité** : Tests unitaires sans dépendances externes
- **Évolutivité** : Ajout facile de nouveaux adaptateurs

### Principes SOLID
- ✅ Single Responsibility Principle
- ✅ Open/Closed Principle
- ✅ Liskov Substitution Principle
- ✅ Interface Segregation Principle
- ✅ Dependency Inversion Principle

## 📚 Documentation et Conception

Vous trouverez ci-dessous les livrables du projet (Diagramme UML, User Stories, Bilan) :

- [📄 Accéder au Document de Conception (Google Doc)](https://docs.google.com/document/d/13RerG3MVmwmGIiNZPSzYJ1h8Hfliyjjpn4euPOOiAaA/edit?tab=t.0)
- [📄 Architecture Hexagonale - Guide Complet](ARCHITECTURE_HEXAGONALE.md)
- [📄 Transformation en Architecture Hexagonale](ARCHITECTURE_PURE_HEXAGONALE.md)

> **Note :** Ces documents contiennent le diagramme de classes UML, la liste des User Stories, le bilan technique et les détails de l'architecture.

## 🔧 Configuration

### Base de Données
Par défaut, l'application utilise H2 en mémoire. Configuration dans `application.properties` :

```properties
spring.datasource.url=jdbc:h2:mem:simplecashdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
```

### Données de Test
Des données de test sont chargées au démarrage via `data.sql` :
- 1 conseiller
- 1 client
- 2 comptes (courant et épargne)
- 1 carte bancaire

## 👥 Auteur

**Mokhtar Amairi**

## 📄 License

Ce projet est sous licence MIT.

## 🙏 Remerciements

Projet développé dans le cadre d'un exercice d'architecture logicielle moderne.

---

⭐ **N'hésitez pas à explorer le code pour voir l'architecture hexagonale en action !**
