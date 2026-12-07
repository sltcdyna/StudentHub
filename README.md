# StudentHub — Documentation Officielle du Projet

StudentHub est une application Android native destinée aux étudiants, conçue pour regrouper au sein d'une interface unique et rassurante la gestion du budget, le suivi des études, la planification des repas et la gestion des courses.

L'application est entièrement développée en Kotlin avec Jetpack Compose et Material 3. Elle fonctionne de manière 100 % locale, sans nécessiter de création de compte utilisateur, de serveur distant ni de collecte de données personnelles.

---

## Sommaire

- [Guide d'évaluation et de navigation pour l'enseignant](GUIDE_PROFESSEUR.md)
1. [Présentation du projet](#présentation-du-projet)
2. [Philosophie et principes fondamentaux](#philosophie-et-principes-fondamentaux)
3. [Fonctionnalités détaillées par écran](#fonctionnalités-détaillées-par-écran)
4. [Architecture logicielle et flux de données](#architecture-logicielle-et-flux-de-données)
5. [Règles de calcul et rigueur financière](#règles-de-calcul-et-rigueur-financière)
6. [Organisation des dossiers et rôle des fichiers](#organisation-des-dossiers-et-rôle-des-fichiers)
7. [Intégrations matérielles, API et notifications](#intégrations-matérielles-api-et-notifications)
8. [Tests unitaires et validation](#tests-unitaires-et-validation)
9. [Prérequis, compilation et exécution](#prérequis-compilation-et-exécution)
10. [Livrables pour l'évaluation](#livrables-pour-lévaluation)

---

## Présentation du projet

Le projet StudentHub répond à un besoin concret d'organisation quotidienne pour les étudiants. L'application vise un niveau de finition et de stabilité proche d'une publication réelle sur le Google Play Store.

Elle combine la gestion financière personnelle, le suivi des échéances scolaires, la préparation de repas économiques et la tenue d'une liste de courses intelligente équipée d'un scanner de codes-barres.

---

## Philosophie et principes fondamentaux

- **Confidentialité et fonctionnement local** : Aucune donnée personnelle ne quitte l'appareil. La base de données Room et les préférences DataStore sont stockées exclusivement en local.
- **Fonctionnement hors ligne** : Toutes les fonctionnalités de gestion (budget, devoirs, recettes locales, liste de courses) restent pleinement opérationnelles sans connexion Internet. Les appels réseau (Open Food Facts et TheMealDB) sont optionnels et gèrent gracieusement l'absence de réseau.
- **Rigueur financière** : Tous les montants monétaires sont manipulés en centimes sous forme d'entiers longs (`Long`) pour garantir l'absence totale d'erreurs d'arrondi associées aux nombres à virgule flottante (`Float` ou `Double`).
- **Interface apaisante** : L'interface s'appuie sur le design system Material 3 avec des teintes pastel, des cartes arrondies et des composants accessibles.

---

## Fonctionnalités détaillées par écran

### 1. Tableau de bord (Accueil — HomeScreen)
- Synthèse financière globale présentant le solde disponible du mois et le budget hebdomadaire estimé.
- Présentation dynamique du compagnon virtuel (mascotte) qui réagit selon l'état des finances et la réalisation des tâches.
- Raccourcis d'accès rapide vers les modules Études, Budget et Repas.
- Section dédiée aux devoirs et examens urgents prévus dans les 7 prochains jours.
- Carte d'objectif d'épargne mensuel avec jauge de progression visuelle.
- Bannières d'alerte automatiques déclenchées lorsqu'une catégorie de dépense dépasse 80 % de son plafond.

### 2. Gestion du budget (Finances — MoneyScreen)
- Enregistrement des opérations financières sous forme de dépenses ou de revenus.
- Categorisation des dépenses : Logement, Transport, Alimentation, Loisirs et Autres.
- Categorisation des revenus : Salaire, APL / Aides et Autres revenus.
- Onglets de filtrage : Vue d'ensemble, Dépenses seules, Revenus seuls.
- Masquage / affichage du solde pour préserver la confidentialité en public.
- Graphique circulaire (donut chart) représentant la répartition en pourcentage des dépenses du mois par catégorie.
- Boîte de dialogue d'ajout d'opération avec sélecteur de date localisé et validation des montants.

### 3. Suivi des études (Devoirs et examens — StudiesScreen)
- Organisation des échéances académiques par matière, titre, date et type (Devoir vs Examen).
- Recherche textuelle par mots-clés dans les titres et matières.
- Filtres rapides : Toutes les échéances, À faire, Terminées.
- Planification automatique d'un rappel local par notification système la veille de l'échéance grâce à WorkManager.
- Prise en charge explicite du refus de la permission de notification avec message d'information (« rappels désactivés ») sans altérer l'usage de l'écran.

### 4. Planification des repas (MealsScreen)
- Catalogue de recettes économiques préchargé localement dans les ressources (`recipes_catalog.json`).
- Consultation de recettes en ligne via l'API TheMealDB avec mise en cache et gestion des erreurs de connexion.
- Calcul automatique du coût par portion (prix total des ingrédients divisé par le nombre de portions).
- Filtres de recettes par coût maximum par portion, temps de préparation maximum en minutes et régime alimentaire (Tout, Végétarien, Sans porc).
- Ajout direct des ingrédients manquants d'une recette dans la liste de courses en un clic.

### 5. Liste de courses et scanner (CoursesScreen)
- Gestion réactive des articles à acheter avec coche d'accomplissement.
- Calcul en temps réel du total estimé du panier (somme des prix unitaires × quantités).
- Scanner de codes-barres en direct utilisant CameraX et Google ML Kit Barcode Scanning.
- Autocomplétion automatique du nom des produits scannés via l'API Open Food Facts.
- Saisie manuelle de secours garantie si la caméra est refusée ou en cas d'absence de réseau Internet.
- Action de validation des courses : enregistre automatiquement le total des articles cochés en tant que dépense dans la catégorie « Alimentation » et nettoie la liste.

### 6. Profil et personnalisation (ProfileScreen)
- Configuration du prénom de l'étudiant et de son objectif d'épargne mensuel.
- Définition sur mesure des plafonds de dépenses mensuels pour chaque catégorie.
- Choix de la mascotte parmi 6 compagnons animaux (Chat, Chien, Lapin, Renard, Panda, Capybara) avec mise à jour intelligente du prénom par défaut.
- Sélection parmi 6 thèmes pastel Material 3 (Lavande, Ciel, Rose, Menthe, Crème, Nuit) s'appliquant instantanément à l'ensemble de l'application et ajustant la transparence des barres système.
- Réinitialisation des données de démonstration et sauvegarde réactive dans DataStore Preferences.

---

## Architecture logicielle et flux de données

L'application applique les recommandations officielles Google pour le développement Android moderne (Architecture Guideline) :

```text
Interface Compose (View) <---> ViewModel (UiState / StateFlow) <---> Repository <---> Room / DataStore / API
```

- **Couche UI** : Composables Jetpack Compose déclaratifs et autonomes. Ils ne contiennent aucune logique métier.
- **Couche ViewModel** : Gestionnaires d'état exposant un `StateFlow` immuable et réactif.
- **Couche Domain** : Classes et objets Kotlin pur regroupant les règles de calcul, validations et moteurs de recommandation sans dépendance Android.
- **Couche Data** : Repositories centralisant la persistance SQLite (Room), les préférences (DataStore) et les requêtes HTTP.
- **Injection de dépendances** : Dagger Hilt pour la fourniture des instances uniques (Singletons) de base de données, DAO et DataStore.

---

## Règles de calcul et rigueur financière

- **Solde disponible du mois** = Somme des revenus du mois en cours − Somme des dépenses du mois en cours.
- **Budget hebdomadaire** = Solde disponible du mois ÷ Nombre de semaines restantes dans le mois.
- **Alerte de dépense** = Déclenchée dès que la somme des dépenses d'une catégorie atteint ou dépasse 80 % du plafond mensuel configuré pour cette catégorie.
- **Coût par portion** = Somme des prix des ingrédients de la recette ÷ Nombre de portions.
- **Total du panier de courses** = Somme pour chaque produit de (Prix unitaire estimé en centimes × Quantité).
- **Représentation monétaire** = Tous les prix et montants sont manipulés en entiers longs (`Long`) représentant des centimes d'euros (ex: 12,50 € = 1250L).

---

## Organisation des dossiers et rôle des fichiers

L'ensemble du projet Git est structuré depuis la racine `StudentHub/` comme suit :

```text
StudentHub/                          # RACINE DU PROJET GITHUB
│
├── .github/                          # Configuration GitHub & Directives Copilot
│   └── copilot-instructions.md       # Directives d'agent GitHub Copilot
│
├── app/                              # MODULE PRINCIPAL DE L'APPLICATION ANDROID
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   └── recipes_catalog.json # Catalogue initial de recettes JSON
│   │   │   │
│   │   │   ├── java/com/dyna/studenthub/ # CODE SOURCE KOTLIN DE L'APPLICATION
│   │   │   │   ├── data/             # Couche Accès aux données & Repositories
│   │   │   │   │   ├── local/        # Base de données Room (AppDatabase, DAOs, Entities)
│   │   │   │   │   ├── OpenFoodFactsRepository.kt # Client API Open Food Facts
│   │   │   │   │   ├── RecipeCatalogLoader.kt     # Chargeur de recettes JSON
│   │   │   │   │   └── TheMealDbRepository.kt     # Client API TheMealDB
│   │   │   │   ├── di/               # Modules d'injection de dépendances Hilt
│   │   │   │   │   ├── DatabaseModule.kt     # Injection Room Database & DAOs
│   │   │   │   │   ├── PreferencesModule.kt  # Injection DataStore Preferences
│   │   │   │   │   └── StudentHubApplication.kt # Classe Application Hilt
│   │   │   │   ├── domain/           # Logique métier pure Kotlin & Calculs
│   │   │   │   │   ├── GroceryCalculations.kt # Calculs du panier de courses
│   │   │   │   │   ├── HomeCalculations.kt    # Calculs d'accueil & Compagnon
│   │   │   │   │   ├── MealCalculations.kt    # Calculs des coûts par portion
│   │   │   │   │   ├── Money.kt               # Calculs de solde et budget hebdo
│   │   │   │   │   ├── ProfilePreferences.kt  # Clés de stockage DataStore
│   │   │   │   │   ├── ProfileValidation.kt   # Validation des montants
│   │   │   │   │   ├── RecommendationEngine.kt# Suggestion intelligente de repas
│   │   │   │   │   ├── StudentHubDestination.kt# Destinataires de navigation
│   │   │   │   │   └── TaskCalculations.kt    # Traitement des échéances
│   │   │   │   ├── navigation/       # Composants de navigation
│   │   │   │   │   ├── StudentHubBottomBar.kt# Barre d'onglets Material 3
│   │   │   │   │   └── StudentHubNavHost.kt   # Graphe de navigation Compose
│   │   │   │   ├── notification/     # Tâches en arrière-plan WorkManager
│   │   │   │   │   └── TaskReminderWorker.kt  # Rappels locaux la veille des devoirs
│   │   │   │   ├── ui/               # Interface utilisateur Jetpack Compose
│   │   │   │   │   ├── MainActivity.kt        # Activité Android principale
│   │   │   │   │   ├── StudentHubApp.kt       # Racine Compose & Gestion thèmes
│   │   │   │   │   ├── screen/                # Écrans Compose (Home, Money, Studies, etc.)
│   │   │   │   │   └── theme/                 # Thème Material 3 & Mode Nuit
│   │   │   │   └── viewmodel/        # ViewModels réactifs (StateFlow)
│   │   │   │       ├── CoursesViewModel.kt
│   │   │   │       ├── HomeViewModel.kt
│   │   │   │       ├── MealsViewModel.kt
│   │   │   │       ├── MoneyViewModel.kt
│   │   │   │       ├── ProfileViewModel.kt
│   │   │   │       └── StudiesViewModel.kt
│   │   │   │
│   │   │   ├── res/                  # RESSOURCES ANDROID (Images, XML, Thèmes)
│   │   │   │   ├── drawable-nodpi/   # Images des mascottes animaux (Chat, Chien, etc.)
│   │   │   │   ├── values/           # Strings, Couleurs, Thèmes XML
│   │   │   │   └── values-night/     # Thème Nuit XML
│   │   │   └── AndroidManifest.xml   # Manifeste de l'application Android
│   │   │
│   │   └── test/java/com/dyna/studenthub/ # SUITE DE 32 TESTS UNITAIRES AUTOMATISÉS
│   │       ├── GroceryCalculationsTest.kt
│   │       ├── HomeCalculationsTest.kt
│   │       ├── MealCalculationsTest.kt
│   │       ├── MoneyCalculationsTest.kt
│   │       ├── OpenFoodFactsParserTest.kt
│   │       ├── ProfileValidationTest.kt
│   │       ├── RecommendationEngineTest.kt
│   │       └── TaskCalculationsTest.kt
│   └── build.gradle.kts             # Configuration Gradle du module app
│
├── presentation/                     # SLIDES DE LA PRÉSENTATION BEAMER PDF
│   ├── README.md                     # Documentation de la présentation
│   └── slides.pdf                    # Présentation Beamer officielle (3 slides)
│
├── store/                            # LIVRABLES DU STORE LISTING PLAY STORE
│   ├── full_description.txt          # Description complète du produit
│   ├── icon.png                      # Icône officielle de l'application (512x512 px)
│   ├── README.md                     # Documentation du dossier store
│   ├── short_description.txt         # Description courte (77 car., max 80)
│   └── title.txt                     # Titre officiel de l'application
│
├── gradle/                           # WRAPPER GRADLE & VERSION CATALOG
│   └── libs.versions.toml            # Gestionnaire centralisé des dépendances Android
│
├── .gitignore                        # Règles d'exclusion Git (exclut build, secrets, caches)
├── AGENTS.md                         # Consignes de l'agent IA de développement
├── AI_LOG.md                         # Journal de développement IA & Bilan réflexif
├── build.gradle.kts                  # Configuration Gradle racine
├── gradle.properties                 # Propriétés de compilation Gradle / JVM
├── gradlew                           # Script d'exécution Gradle Wrapper Linux/macOS
├── gradlew.bat                       # Script d'exécution Gradle Wrapper Windows
├── README.md                         # Documentation officielle principale du projet
└── settings.gradle.kts               # Configuration des modules de projet Gradle
```
```

---

## Intégrations matérielles, API et notifications

1. **Caméra et vision (Hardware)** : Intégration de CameraX (`PreviewView`, `ProcessCameraProvider`) couplé à Google ML Kit Barcode Scanning pour l'analyse d'images en temps réel et la détection de codes EAN/UPC.
2. **Services Web et API distantes** : Consommation de l'API REST Open Food Facts pour récupérer le nom des produits scannés, et de l'API TheMealDB pour suggérer des recettes. Gestion intégrée des cas d'absence de réseau (mode dégradé local).
3. **Notifications planifiées** : Utilisation de WorkManager (`TaskReminderWorker`) pour planifier de façon fiable un rappel la veille de chaque devoir, même si l'application a été fermée.

---

## Tests unitaires et validation

L'ensemble de la logique métier est couverte par 32 tests unitaires automatisés situés dans le dossier `app/src/test/java/com/dyna/studenthub/` :

- `MoneyCalculationsTest.kt` : Validation du solde, du budget hebdomadaire et du parsing des centimes.
- `GroceryCalculationsTest.kt` : Validation des totaux de paniers et de la conversion en dépenses Alimentation.
- `MealCalculationsTest.kt` : Validation des calculs de coût par portion.
- `HomeCalculationsTest.kt` : Validation de l'humeur du compagnon, des alertes 80 % et des tâches urgentes sous 7 jours.
- `TaskCalculationsTest.kt` : Validation des filtres d'échéances et de la gestion des dates.
- `RecommendationEngineTest.kt` : Validation des algorithmes de suggestion de repas.
- `OpenFoodFactsParserTest.kt` : Validation de l'analyse des données de l'API et des cas sans réseau.
- `ProfileValidationTest.kt` : Validation des saisis de plafonds et d'objectifs d'épargne.

---

## Prérequis, compilation et exécution

### Prérequis de développement
- Android Studio Ladybug (version 2024.2.1 ou plus récente).
- Java Development Kit (JDK) 17.
- SDK Android API 35 (compileSdk 37, minSdk 30).

### Commandes de compilation Gradle

Depuis la racine du projet :

- **Compiler l'application en mode Debug** :
  ```bash
  ./gradlew assembleDebug
  ```

- **Exécuter l'ensemble des 32 tests unitaires** :
  ```bash
  ./gradlew test
  ```

- **Installer l'application sur un appareil ou émulateur connecté** :
  ```bash
  ./gradlew installDebug
  ```

---

## Livrables pour l'évaluation

- **Slides de la présentation en PDF** : Dossier `presentation/` (`presentation/slides.pdf`)
- **Directives de l'agent IA** : `AGENTS.md` et `.github/copilot-instructions.md`
- **Journal de développement IA et bilan réflexif** : `AI_LOG.md`
- **Dossier de présentation pour le store** : `store/`
  - `store/title.txt` : Titre officiel
  - `store/short_description.txt` : Description courte (77 caractères, limite à 80 max)
  - `store/full_description.txt` : Description complète
  - `store/icon.png` : Icône de l'application (512 × 512 px)
  - `store/screenshots/` : 14 captures d'écran réelles de l'application (`screenshot_01.jpeg` à `screenshot_14.jpeg`)
  - `store/README.md` : Guide du contenu du store
