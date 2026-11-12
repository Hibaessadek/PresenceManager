# PresenceManager

Application Android native développée en Kotlin et XML destinée à la gestion moderne des présences des stagiaires par les formateurs.

---

## 1. Présentation générale du projet

PresenceManager est une solution mobile complète conçue pour accompagner les formateurs dans la gestion quotidienne de leurs cours. L'application permet d'effectuer la prise de présence, de consulter la structure des groupes, de suivre l'historique des séances et d'analyser les statistiques d'assiduité à travers une interface ergonomique, réactive et conforme aux standards Android.

---

## 2. Objectifs du projet

- Concevoir des interfaces utilisateur modernes et fluides à l'aide des composants Material Design et XML Views.
- Implémenter une architecture naviguant efficacement entre les différentes activités via des `Intent` explicites.
- Intégrer une gestion avancée des événements tactiles (`OnClickListener`, `OnLongClickListener`, `GestureDetector` pour les double-clics).
- Mettre en œuvre des menus contextuels interactifs (Contextual Action Bar - CAB, `PopupMenu`).
- Exploiter les boîtes de dialogue modales (`AlertDialog`) enrichies de liens interactifs (`Linkify`, `LinkMovementMethod`).
- Offrir une structure de projet propre, maintenable et prête pour le déploiement sur GitHub.

---

## 3. Technologies utilisées

- **IDE :** Android Studio
- **Langage de programmation :** Kotlin
- **Interface graphique :** XML (Android Views, Material Components, Vector Drawables)
- **Gestionnaire de dépendances :** Gradle (Version Catalog `libs.versions.toml`)
- **Plateforme cible :** Android SDK (minSdk 24, targetSdk 37)

---

## 4. Structure du projet

```
PresenceManager/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/presencemanager/
│   │       │   ├── MainActivity.kt
│   │       │   ├── DashboardActivity.kt
│   │       │   ├── GroupesActivity.kt
│   │       │   ├── AppelActivity.kt
│   │       │   ├── HistoriqueActivity.kt
│   │       │   └── StatistiquesActivity.kt
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   │   ├── logo_presence.png
│   │       │   │   ├── ic_profil.xml
│   │       │   │   ├── ic_groupes.xml
│   │       │   │   ├── ic_appel.xml
│   │       │   │   ├── ic_historique.xml
│   │       │   │   ├── ic_statistiques.xml
│   │       │   │   └── bg_badge_red.xml
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_dashboard.xml
│   │       │   │   ├── activity_groupes.xml
│   │       │   │   ├── activity_appel.xml
│   │       │   │   ├── activity_historique.xml
│   │       │   │   └── activity_statistiques.xml
│   │       │   └── menu/
│   │       │       ├── menu_cab_dashboard.xml
│   │       │       └── menu_popup_dashboard.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── screenshots/
│   ├── TP1/
│   │   └── accueil.png
│   ├── TP2/
│   │   └── dashboard.png
│   ├── TP3/
│   └── TP4/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 5. Travaux Pratiques (TP)

### TP1 — Écran d'accueil

- **Présentation :** Écran d'entrée principal de l'application (`MainActivity` et `activity_main.xml`).
- **Fonctionnalités :**
  - Affichage de l'identité visuelle avec le logo de l'application.
  - Titre principal et description du rôle de l'application.
  - Bouton d'action principal *"Commencer l'appel"* (`btnCommencer`) pour accéder au tableau de bord.
  - Pied de page mentionnant la version (`txtFooter`).
- **Capture d'écran :**

![TP1 - Écran d'accueil](screenshots/TP1/accueil.png)

---

### TP2 — Tableau de bord

- **Présentation :** Espace de travail central du formateur (`DashboardActivity` et `activity_dashboard.xml`).
- **Fonctionnalités :**
  - En-tête bleu marine épuré comportant le titre *"Présence Manager"*, le sous-titre *"Tableau de bord"* et l'icône de profil (`imgProfil`).
  - Section d'accueil personnalisée pour l'utilisateur.
  - Grille 2x2 composée de quatre cartes interactives Material Design :
    - **Groupes** (`cardGroupes`) : Fond violet clair.
    - **Faire l'appel** (`cardAppel`) : Fond bleu clair avec badge rouge de notification (**1**).
    - **Historique** (`cardHistorique`) : Fond vert clair.
    - **Statistiques** (`cardStatistiques`) : Fond jaune clair.
  - Pied de page comportant l'identifiant obligatoire `txtFooterDashboard`.
- **Capture d'écran :**

![TP2 - Tableau de bord](screenshots/TP2/dashboard.png)

---

### TP3 — Navigation et Gestion des événements

- **Présentation :** Implémentation des interactions tactiles avancées et de la navigation inter-activités.
- **Fonctionnalités :**
  - Navigation par `Intent` explicite depuis `MainActivity` et depuis chaque carte du tableau de bord vers les activités cibles (`GroupesActivity`, `AppelActivity`, `HistoriqueActivity`, `StatistiquesActivity`).
  - Gestion des appuis longs (`OnLongClickListener`) sur les cartes *Groupes* et *Faire l'appel* pour afficher des messages d'information courts (`Toast`) sans déclencher la navigation.
  - Détection du double-clic (`GestureDetector` et `SimpleOnGestureListener`) sur `imgProfil` pour afficher une boîte de dialogue *À propos*.
  - Consultation des informations du développeur via un clic simple sur les pieds de page (`txtFooter` et `txtFooterDashboard`), affichant une boîte `AlertDialog` avec lien GitHub interactif (`Linkify.WEB_URLS`, `LinkMovementMethod`).
- **Captures d'écran :** *(Captures complémentaires à placer dans `screenshots/TP3/`)*

---

### TP4 — Menus contextuels et Pop-up (CAB & PopupMenu)

- **Présentation :** Intégration des composants de menus dynamiques et contextuels sur le tableau de bord.
- **Fonctionnalités :**
  - Bouton **CAB** (bleu `#2563EB`, `btnCab`) : Déclenche la barre d'action contextuelle (`startSupportActionMode`) chargeant `menu_cab_dashboard.xml`. Propose l'action *"Afficher"* (`AlertDialog` d'information) et l'action *"Terminer"* (`mode.finish()`).
  - Bouton **Pop-up** (vert `#0F766E`, `btnPopup`) : Déclenche un menu flottant `PopupMenu` chargeant `menu_popup_dashboard.xml`. Propose les actions *"Ouvrir Groupes"* (navigation explicite vers `GroupesActivity`) et *"Informations"* (affichage de la boîte du développeur).
- **Captures d'écran :** *(Captures complémentaires à placer dans `screenshots/TP4/`)*

---

## 6. Galerie des captures d'écran

### TP1 — Écran d'accueil
![TP1 - Écran d'accueil](screenshots/TP1/accueil.png)

### TP2 — Tableau de bord
![TP2 - Tableau de bord](screenshots/TP2/dashboard.png)

### TP3 — Navigation & Événements
*(Emplacement réservé : `screenshots/TP3/navigation.png`, `screenshots/TP3/a_propos.png`, `screenshots/TP3/developpeur.png`)*

### TP4 — Menus CAB & Pop-up
*(Emplacement réservé : `screenshots/TP4/cab.png`, `screenshots/TP4/popup.png`)*

---

## 7. Installation et exécution

### Prérequis
- Android Studio Ladybug ou version ultérieure.
- JDK 11 ou supérieur.
- Android SDK avec API 37 (compatible à partir de l'API 24 / Android 7.0).
- Émulateur Android ou appareil physique sous Android 7.0+.

### Étapes d'installation
1. Cloner le dépôt Git :
   ```bash
   git clone https://github.com/Hibaessadek/PresenceManager.git
   ```
2. Ouvrir le projet dans Android Studio :
   - Sélectionner **File > Open...**
   - Choisir le dossier racine `PresenceManager`.
3. Synchroniser les dépendances Gradle :
   - Cliquer sur **Sync Project with Gradle Files**.
4. Exécuter l'application :
   - Sélectionner l'émulateur ou l'appareil cible.
   - Cliquer sur le bouton **Run 'app'** (`Shift + F10`).

---

## 8. Informations du développeur

- **Développeur :** Hibaessadek
- **Projet :** PresenceManager
- **Dépôt GitHub :** https://github.com/Hibaessadek/PresenceManager

---

## 9. Conclusion

Le projet PresenceManager démontre la mise en œuvre d'une application Android native structurée, combinant une interface utilisateur soignée en XML Views avec une logique événementielle Kotlin robuste. L'organisation modulaire du code et la gestion rigoureuse des ressources garantissent une évolutivité aisée pour l'intégration de nouvelles fonctionnalités.
