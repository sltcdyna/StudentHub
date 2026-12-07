# Guide de Navigation et d'Évaluation du Code — StudentHub

Ce document est conçu pour permettre à l'enseignant d'évaluer rapidement et facilement la structure, l'architecture et les livrables du projet **StudentHub**.

---

## Sommaire Rapide du Code par Fonctionnalité

### 1. Interface Utilisateur & Écrans Compose
- **Tableau de Bord (Accueil)** : [`HomeScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/HomeScreen.kt)
- **Gestion du Budget** : [`MoneyScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/MoneyScreen.kt)
- **Suivi des Études & Devoirs** : [`StudiesScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/StudiesScreen.kt)
- **Planification des Repas** : [`MealsScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/MealsScreen.kt)
- **Liste de Courses & Scanner** : [`CoursesScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/CoursesScreen.kt)
- **Profil, Compagnon & Thèmes** : [`ProfileScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/ProfileScreen.kt)
- **Thèmes Material 3 & Couleurs Pastel** : [`Theme.kt`](app/src/main/java/com/dyna/studenthub/ui/theme/Theme.kt)

### 2. Gestionnaires d'État MVVM (ViewModels)
- [`HomeViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/HomeViewModel.kt)
- [`MoneyViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/MoneyViewModel.kt)
- [`StudiesViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/StudiesViewModel.kt)
- [`MealsViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/MealsViewModel.kt)
- [`CoursesViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/CoursesViewModel.kt)
- [`ProfileViewModel.kt`](app/src/main/java/com/dyna/studenthub/viewmodel/ProfileViewModel.kt)

### 3. Logique Métier & Calculs Purs (Pure Kotlin)
- **Calculs financiers (Centimes `Long`)** : [`Money.kt`](app/src/main/java/com/dyna/studenthub/domain/Money.kt)
- **Règles du tableau de bord & Compagnon** : [`HomeCalculations.kt`](app/src/main/java/com/dyna/studenthub/domain/HomeCalculations.kt)
- **Calculs du panier de courses** : [`GroceryCalculations.kt`](app/src/main/java/com/dyna/studenthub/domain/GroceryCalculations.kt)
- **Calculs de coût par portion** : [`MealCalculations.kt`](app/src/main/java/com/dyna/studenthub/domain/MealCalculations.kt)
- **Filtres d'échéances des devoirs** : [`TaskCalculations.kt`](app/src/main/java/com/dyna/studenthub/domain/TaskCalculations.kt)
- **Clés de stockage DataStore** : [`ProfilePreferences.kt`](app/src/main/java/com/dyna/studenthub/domain/ProfilePreferences.kt)

### 4. Persistance des Données Locales (Room & DataStore)
- **Configuration Base Room** : [`AppDatabase.kt`](app/src/main/java/com/dyna/studenthub/data/local/AppDatabase.kt)
- **Interfaces d'accès SQLite DAOs** : [`Daos.kt`](app/src/main/java/com/dyna/studenthub/data/local/Daos.kt)
- **Entités persistantes** : [`Entities.kt`](app/src/main/java/com/dyna/studenthub/data/local/Entities.kt)
- **Repositories réactifs** : [`Repositories.kt`](app/src/main/java/com/dyna/studenthub/data/local/Repositories.kt)

### 5. Intégrations Matérielles & API Extérieures
- **Scanner CameraX + ML Kit** : Intégré dans [`CoursesScreen.kt`](app/src/main/java/com/dyna/studenthub/ui/screen/CoursesScreen.kt)
- **API Open Food Facts** : [`OpenFoodFactsRepository.kt`](app/src/main/java/com/dyna/studenthub/data/OpenFoodFactsRepository.kt)
- **API TheMealDB** : [`TheMealDbRepository.kt`](app/src/main/java/com/dyna/studenthub/data/TheMealDbRepository.kt)
- **Notifications WorkManager** : [`TaskReminderWorker.kt`](app/src/main/java/com/dyna/studenthub/notification/TaskReminderWorker.kt)

### 6. Suite de 32 Tests Unitaires
Toutes les règles de calcul métier sont vérifiées dans [`app/src/test/java/com/dyna/studenthub/`](app/src/test/java/com/dyna/studenthub/).

### 7. Livrables d'Évaluation Exigés par le Sujet
- **Slides de la Présentation (Beamer PDF)** : Dossier [`presentation/`](presentation/) ([`presentation/slides.pdf`](presentation/slides.pdf))
- **Journal Développement IA & Bilan** : [`AI_LOG.md`](AI_LOG.md)
- **Consignes Agent IA** : [`AGENTS.md`](AGENTS.md)
- **Fichiers Store Listing** : Dossier [`store/`](store/) (`title.txt`, `short_description.txt`, `full_description.txt`, `icon.png`, [`store/screenshots/`](store/screenshots/))
