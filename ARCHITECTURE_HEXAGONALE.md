# Architecture Hexagonale - SimpleCash

## 📐 Structure du Projet

Le projet utilise une **architecture hexagonale** (Ports & Adapters) qui sépare clairement :
- Le **domaine métier** (logique indépendante)
- L'**application** (orchestration des use cases)
- L'**infrastructure** (détails techniques)

```
com.example.projet_amairi_mokhtar/
│
├── domain/                              # 🔵 CŒUR MÉTIER (indépendant)
│   ├── model/                           # Entités métier pures (sans JPA)
│   │   ├── Client.java
│   │   ├── Conseiller.java
│   │   ├── Compte.java
│   │   ├── CompteCourant.java
│   │   ├── CompteEpargne.java
│   │   ├── CarteBancaire.java
│   │   └── TypeCarte.java
│   │
│   └── port/                            # Interfaces (contrats)
│       ├── in/                          # 📥 Ports d'entrée (Use Cases)
│       │   ├── ManageClientUseCase.java
│       │   ├── ManageConseillerUseCase.java
│       │   ├── EffectuerVirementUseCase.java
│       │   └── SimulerCreditUseCase.java
│       │
│       └── out/                         # 📤 Ports de sortie (Repositories)
│           ├── ClientRepositoryPort.java
│           ├── ConseillerRepositoryPort.java
│           ├── CompteRepositoryPort.java
│           └── CarteBancaireRepositoryPort.java
│
├── application/                         # 🟢 COUCHE APPLICATION
│   └── service/                         # Implémentations des use cases
│       ├── ClientApplicationService.java
│       ├── ConseillerApplicationService.java
│       ├── VirementApplicationService.java
│       └── CreditApplicationService.java
│
└── infrastructure/                      # 🟡 COUCHE INFRASTRUCTURE
    └── adapter/
        ├── in/                          # Adaptateurs d'entrée
        │   └── web/                     # Contrôleurs REST
        │       ├── ClientWebAdapter.java
        │       ├── ConseillerWebAdapter.java
        │       ├── VirementWebAdapter.java
        │       └── CreditWebAdapter.java
        │
        └── out/                         # Adaptateurs de sortie
            └── persistence/             # Persistance JPA
                ├── entity/              # Entités JPA
                │   ├── ClientJpaEntity.java
                │   ├── ConseillerJpaEntity.java
                │   ├── CompteJpaEntity.java
                │   ├── CompteCourantJpaEntity.java
                │   ├── CompteEpargneJpaEntity.java
                │   └── CarteBancaireJpaEntity.java
                │
                ├── repository/          # Repositories JPA
                │   ├── ClientJpaRepository.java
                │   ├── ConseillerJpaRepository.java
                │   ├── CompteJpaRepository.java
                │   └── CarteBancaireJpaRepository.java
                │
                ├── mapper/              # Mappers JPA ↔ Domain
                │   └── PersistenceMapper.java
                │
                └── [Adapters]           # Implémentations des ports
                    ├── ClientPersistenceAdapter.java
                    ├── ConseillerPersistenceAdapter.java
                    ├── ComptePersistenceAdapter.java
                    └── CarteBancairePersistenceAdapter.java
```

## 🎯 Principes de l'Architecture Hexagonale

### 1. **Domaine** (Cœur)
- **Indépendant** de toute technologie (JPA, Spring, etc.)
- Contient la **logique métier pure**
- Définit les **contrats** (ports) sans connaître les implémentations

### 2. **Application**
- Orchestre les **use cases** métier
- Implémente les **ports d'entrée**
- Utilise les **ports de sortie** (sans connaître leur implémentation)

### 3. **Infrastructure**
- Contient tous les **détails techniques**
- **Adaptateurs d'entrée** : REST, GraphQL, CLI, etc.
- **Adaptateurs de sortie** : Base de données, API externes, fichiers, etc.

## 🔄 Flux de Données

```
Client HTTP Request
       ↓
[ClientWebAdapter]              ← Adaptateur d'entrée (REST)
       ↓
[ManageClientUseCase]           ← Port d'entrée (interface)
       ↓
[ClientApplicationService]      ← Implémentation du use case
       ↓
[ClientRepositoryPort]          ← Port de sortie (interface)
       ↓
[ClientPersistenceAdapter]      ← Adaptateur de sortie (JPA)
       ↓
[ClientJpaRepository]           ← Repository Spring Data
       ↓
   Database
```

## 📍 Endpoints API

Tous les endpoints suivent l'architecture hexagonale :

### Clients
- `POST /api/clients` - Créer un client
- `GET /api/clients` - Lister tous les clients
- `GET /api/clients/{id}` - Obtenir un client
- `PUT /api/clients/{id}` - Mettre à jour un client
- `DELETE /api/clients/{id}` - Supprimer un client

### Conseillers
- `POST /api/conseillers` - Créer un conseiller
- `GET /api/conseillers` - Lister tous les conseillers

### Opérations
- `POST /api/operations/virements` - Effectuer un virement

### Crédits
- `GET /api/credits/simuler?montant=X&tauxAnnuel=Y&dureeMois=Z` - Simuler un crédit

## ✅ Avantages de l'Architecture Hexagonale

1. **Testabilité** : Le domaine peut être testé sans dépendances externes
2. **Indépendance** : Changement facile de technologie (BDD, framework web)
3. **Maintenabilité** : Séparation claire des responsabilités
4. **Évolutivité** : Ajout facile de nouveaux adaptateurs (GraphQL, gRPC, etc.)
5. **Clarté** : Ports et use cases rendent l'intention du code explicite

## 📚 Ressources

- [Architecture Hexagonale expliquée](https://alistair.cockburn.us/hexagonal-architecture/)
- [Ports and Adapters Pattern](https://netflixtechblog.com/ready-for-changes-with-hexagonal-architecture-b315ec967749)

```
com.example.projet_amairi_mokhtar/
│
├── domain/                              # 🔵 CŒUR MÉTIER (indépendant)
│   ├── model/                           # Entités métier pures (sans JPA)
│   │   ├── Client.java
│   │   ├── Conseiller.java
│   │   ├── Compte.java
│   │   ├── CompteCourant.java
│   │   ├── CompteEpargne.java
│   │   ├── CarteBancaire.java
│   │   └── TypeCarte.java
│   │
│   └── port/                            # Interfaces (contrats)
│       ├── in/                          # 📥 Ports d'entrée (Use Cases)
│       │   ├── ManageClientUseCase.java
│       │   ├── ManageConseillerUseCase.java
│       │   ├── EffectuerVirementUseCase.java
│       │   └── SimulerCreditUseCase.java
│       │
│       └── out/                         # 📤 Ports de sortie (Repositories)
│           ├── ClientRepositoryPort.java
│           ├── ConseillerRepositoryPort.java
│           ├── CompteRepositoryPort.java
│           └── CarteBancaireRepositoryPort.java
│
├── application/                         # 🟢 COUCHE APPLICATION
│   └── service/                         # Implémentations des use cases
│       ├── ClientApplicationService.java
│       ├── ConseillerApplicationService.java
│       ├── VirementApplicationService.java
│       └── CreditApplicationService.java
│
└── infrastructure/                      # 🟡 COUCHE INFRASTRUCTURE
    └── adapter/
        ├── in/                          # Adaptateurs d'entrée
        │   └── web/                     # Contrôleurs REST
        │       ├── ClientWebAdapter.java
        │       ├── ConseillerWebAdapter.java
        │       ├── VirementWebAdapter.java
        │       └── CreditWebAdapter.java
        │
        └── out/                         # Adaptateurs de sortie
            └── persistence/             # Persistance JPA
                ├── entity/              # Entités JPA
                │   ├── ClientJpaEntity.java
                │   ├── ConseillerJpaEntity.java
                │   ├── CompteJpaEntity.java
                │   ├── CompteCourantJpaEntity.java
                │   ├── CompteEpargneJpaEntity.java
                │   └── CarteBancaireJpaEntity.java
                │
                ├── repository/          # Repositories JPA
                │   ├── ClientJpaRepository.java
                │   ├── ConseillerJpaRepository.java
                │   ├── CompteJpaRepository.java
                │   └── CarteBancaireJpaRepository.java
                │
                ├── mapper/              # Mappers JPA ↔ Domain
                │   └── PersistenceMapper.java
                │
                └── [Adapters]           # Implémentations des ports
                    ├── ClientPersistenceAdapter.java
                    ├── ConseillerPersistenceAdapter.java
                    ├── ComptePersistenceAdapter.java
                    └── CarteBancairePersistenceAdapter.java
```

## 🎯 Principes de l'Architecture Hexagonale

### 1. **Domaine** (Cœur)
- **Indépendant** de toute technologie (JPA, Spring, etc.)
- Contient la **logique métier pure**
- Définit les **contrats** (ports) sans connaître les implémentations

### 2. **Application**
- Orchestre les **use cases** métier
- Implémente les **ports d'entrée**
- Utilise les **ports de sortie** (sans connaître leur implémentation)

### 3. **Infrastructure**
- Contient tous les **détails techniques**
- **Adaptateurs d'entrée** : REST, GraphQL, CLI, etc.
- **Adaptateurs de sortie** : Base de données, API externes, fichiers, etc.

## 🔄 Flux de Données

```
Client HTTP Request
       ↓
[ClientWebAdapter]              ← Adaptateur d'entrée (REST)
       ↓
[ManageClientUseCase]           ← Port d'entrée (interface)
       ↓
[ClientApplicationService]      ← Implémentation du use case
       ↓
[ClientRepositoryPort]          ← Port de sortie (interface)
       ↓
[ClientPersistenceAdapter]      ← Adaptateur de sortie (JPA)
       ↓
[ClientJpaRepository]           ← Repository Spring Data
       ↓
   Database
```

## 📍 Nouveaux Endpoints (Architecture Hexagonale)

Les nouveaux endpoints utilisent l'architecture hexagonale :

### Clients
- `POST /api/v2/clients` - Créer un client
- `GET /api/v2/clients` - Lister tous les clients
- `GET /api/v2/clients/{id}` - Obtenir un client
- `PUT /api/v2/clients/{id}` - Mettre à jour un client
- `DELETE /api/v2/clients/{id}` - Supprimer un client

### Conseillers
- `POST /api/v2/conseillers` - Créer un conseiller
- `GET /api/v2/conseillers` - Lister tous les conseillers

### Opérations
- `POST /api/v2/operations/virements` - Effectuer un virement

### Crédits
- `GET /api/v2/credits/simuler?montant=X&tauxAnnuel=Y&dureeMois=Z` - Simuler un crédit

> **Note** : Les anciens endpoints `/api/*` sont toujours fonctionnels pour assurer la rétrocompatibilité.

## ✅ Avantages de l'Architecture Hexagonale

1. **Testabilité** : Le domaine peut être testé sans dépendances externes
2. **Indépendance** : Changement facile de technologie (BDD, framework web)
3. **Maintenabilité** : Séparation claire des responsabilités
4. **Évolutivité** : Ajout facile de nouveaux adaptateurs (GraphQL, gRPC, etc.)
5. **Clarté** : Ports et use cases rendent l'intention du code explicite

## 🚀 Migration Progressive

L'ancien code et le nouveau coexistent :
- **Ancien** : `service/`, `controller/`, `entity/`, `repository/`
- **Nouveau** : `domain/`, `application/`, `infrastructure/`

Vous pouvez migrer progressivement vers les nouveaux endpoints `/api/v2/*`.

## 📚 Ressources

- [Architecture Hexagonale expliquée](https://alistair.cockburn.us/hexagonal-architecture/)
- [Ports and Adapters Pattern](https://netflixtechblog.com/ready-for-changes-with-hexagonal-architecture-b315ec967749)
