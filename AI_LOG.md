# 🤖 AI Development Log & Bilan Réflexif — StudentHub

Ce document retrace le journal de développement assisté par IA pour l'application **StudentHub**, conformément aux exigences du projet Android final.

---

## 📅 Journal des Séances de Développement

### Séance 1 — 12 Novembre 2026 : Architecture de base, Room Database & DataStore
- **Outil et modèle utilisés** : Android Studio Agent / Claude 3.5 Sonnet.
- **Objectif** : Mettre en place la structure du projet (MVVM + Hilt), la base de données Room pour les transactions, tâches et produits, ainsi que DataStore Preferences pour la gestion du profil utilisateur.
- **Prompts clés** :
  > *"Crée la structure Room pour StudentHub avec les entités Transaction, Task, Product, les DAOs associés et la configuration Hilt DatabaseModule."*  
  > *"Mets en place le DataStore pour sauvegarder le prénom, l'objectif d'épargne et les plafonds mensuels par catégorie."*
- **Ce qui a été accepté / modifié / rejeté** :
  - **Accepté** : La création des interfaces DAO, les entités Room et le module Dagger Hilt.
  - **Modifié** : L'IA proposait initialement de stocker les montants d'argent en `Double`. Conformément aux règles de l'application, tous les montants ont été convertis et imposés en `Long` (centimes d'euros).
  - **Rejeté** : L'utilisation d'une base de données distante ou de Firebase Auth qui était inutilement suggérée par l'outil.
- **Erreurs de l'outil et correctifs** :
  - *Erreur* : Mauvaise gestion des clés de DataStore générant des réinitialisations à chaque recompilation.
  - *Correction* : Unification de toutes les clés de préférences au sein du singleton `ProfilePreferences`.

---

### Séance 2 — 22 Novembre 2026 : Scanner CameraX, Open Food Facts & Notification WorkManager
- **Outil et modèle utilisés** : Android Studio Agent / Gemini 1.5 Pro.
- **Objectif** : Implémenter l'intégration matérielle de la caméra (ML Kit Barcode Scanning), le client HTTP Open Food Facts pour les courses, et la planification des rappels locaux avec WorkManager.
- **Prompts clés** :
  > *"Implémente un scanner de code-barres avec CameraX et ML Kit vision dans CoursesScreen, avec gestion gracieuse du refus de permission."*  
  > *"Crée TaskReminderWorker avec WorkManager pour programmer une notification la veille de l'échéance d'un devoir."*
- **Ce qui a été accepté / modified / rejeté** :
  - **Accepté** : Le pipeline d'analyse CameraX avec ML Kit et le worker WorkManager.
  - **Modifié** : Ajout d'une protection contre le déclenchement en boucle du scanner en stockant l'horodatage du dernier scan (`lastScanAt`).
  - **Rejeté** : La tentative de l'IA de rendre l'application dépendante d'une API externe obligatoire sans fallback local.
- **Erreurs de l'outil et correctifs** :
  - *Erreur* : Fuite de ressources de caméra (CameraProvider non libéré lors du démontage du Composable).
  - *Correction* : Encapsulation dans un `DisposableEffect` assurant la fermeture propre d'Executor et l'appel à `unbindAll()`.

---

### Séance 3 — 30 Novembre 2026 : Personnalisation (Compagnon, Thèmes Material 3) & Corrections UI
- **Outil et modèle utilisés** : Android Studio Agent / Claude 3.5 Sonnet.
- **Objectif** : Corriger les bugs d'affichage au changement de compagnon et de thème, harmoniser l'accessibilité des couleurs pastel et assurer la transparence de la barre de statut.
- **Prompts clés** :
  > *"Corrige les bugs d'affichage surtout le changement de compagnon et de thème dans ProfileScreen et StudentHubApp."*
- **Ce qui a été accepté / modifié / rejeté** :
  - **Accepté** : Le passage à `LazyRow` pour les thèmes et animaux, la mise en place de barres de système transparentes (`WindowCompat.setDecorFitsSystemWindows`), et la propagation dynamique des thèmes.
  - **Modifié** : Mise à niveau de la palette `NIGHT` pour introduire des conteneurs sombres pastel distincts (`primaryContainer`, `secondaryContainer`, `tertiaryContainer`) afin de conserver une hiérarchie visuelle riche en mode sombre.
  - **Rejeté** : Proposition de recharger l'Activity lors du changement de thème ; l'application met à jour le thème réactivement via Compose sans clignotement ni redémarrage.
- **Erreurs de l'outil et correctifs** :
  - *Erreur* : Le prénom du compagnon ne se mettait pas à jour si l'utilisateur changeait d'animal sans personnaliser manuellement le texte.
  - *Correction* : Ajout d'une détection automatique du prénom par défaut lors de la sélection d'un nouvel animal.

---

## 🧠 Bilan Réflexif sur le Développement Assisté par IA

L'utilisation d'agents d'intelligence artificielle au cours du développement de **StudentHub** a constitué une expérience d'ingénierie particulièrement enrichissante. Elle a permis de mesurer précisément les apports et les limites de ces outils dans le cadre d'un projet Android moderne.

### ⚡ Gain de temps majeur
L'IA a été un accélérateur considérable sur le code répétitif (*boilerplate code*) et la mise en place d'architectures standards :
1. **Implémentation des DAOs et entités Room** : La conversion entre modèles de données et tables SQLite a été réalisée en quelques secondes.
2. **Création des interfaces Jetpack Compose** : La mise en page initiale des formulaires, cartes et listes a été considérablement accélérée.
3. **Rédaction des tests unitaires** : La génération des tests pour les règles métier (`MoneyCalculations`, `HomeCalculations`, `GroceryCalculations`) a permis d'obtenir rapidement une couverture de 32 tests unitaires passants.

### ⚠️ Pièges & Hallucinations observés
Malgré ces gains de temps, l'agent IA nécessite une vigilance permanente et des directives claires :
- **Perte de contexte sur la précision monétaire** : L'IA proposait régulièrement d'utiliser des types `Float` ou `Double` pour manipuler l'argent, risquant d'introduire des erreurs d'arrondi. Il a fallu lui imposer strictly les types `Long` en centimes.
- **Gestion imparfaite des cycles de vie** : Sur CameraX et WorkManager, les premiers extraits de code générés par l'IA manquaient de nettoyage approprié des ressources (`DisposableEffect`, annulation des coroutines), ce qui aurait provoqué des fuites de mémoire.
- **Homogénéité visuelle en mode sombre** : L'IA avait tendance à réutiliser une couleur de conteneur unique pour le mode Nuit, rendant toutes les cartes identiques. Un ajustement manuel des conteneurs pastel sombres a été nécessaire.

### 🔮 Ce que je ferai différemment
Pour un futur projet, j'imposerais dès le départ un fichier de directives encore plus strict (`AGENTS.md`) intégrant des contraintes sur le contraste des couleurs et la gestion du lifecycle. Je systématiserais également les tests Compose UI en parallèle de la génération d'écrans pour détecter les régressions visuelles au plus tôt.
