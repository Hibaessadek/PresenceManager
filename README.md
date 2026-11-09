# PresenceManager

Application Android native conçue pour la gestion de la présence des stagiaires par les formateurs.

## 1. Présentation du projet

PresenceManager est une application mobile développée sous Android Studio avec Kotlin et XML Views. Elle offre aux formateurs une interface intuitive permettant de naviguer entre différentes fonctionnalités pédagogiques, notamment l'organisation des groupes, la prise d'appel, la consultation de l'historique et le suivi des statistiques.

## 2. Objectifs

- Offrir une interface utilisateur moderne, réactive et conforme aux principes de conception Android.
- Assurer une navigation fluide entre l'écran d'accueil, le tableau de bord et les modules fonctionnels.
- Mettre en œuvre une gestion variée des événements tactiles (clics simples, appuis longs, double-clics).
- Structurer le code source selon les meilleures pratiques du développement mobile natif Android.

## 3. Fonctionnalités

- **Écran d'accueil (TP01) :** Page d'entrée affichant l'identité visuelle de l'application, sa description et le bouton d'accès au tableau de bord.
- **Tableau de bord (TP02) :** Interface principale organisée sous forme de grille 2x2 donnant accès aux quatre sous-modules principaux avec des codes couleurs distincts et des badges d'alerte.
- **Gestion des groupes :** Module permettant d'accéder à la liste des groupes de stagiaires.
- **Faire l'appel :** Module dédié à la saisie de la présence lors d'une séance.
- **Historique :** Module de suivi et de consultation des séances d'appel antérieures.
- **Statistiques :** Module de visualisation des taux de présence et d'assiduité.
- **Gestion des événements utilisateur :** Prise en charge des interactions simples et avancées sur les composants graphiques.

## 4. Technologies utilisées

- Android Studio
- Kotlin
- XML
- Android SDK

## 5. Gestion des événements

- **OnClickListener :** Déclenché lors du clic sur le bouton d'accueil pour ouvrir le tableau de bord, lors du clic simple sur les cartes du tableau de bord pour naviguer vers les activités respectives, ainsi que sur les textes de version du pied de page pour afficher les informations du développeur.
- **OnLongClickListener :** Utilisé sur la carte *Groupes* et la carte *Faire l'appel* pour afficher des messages d'information courts (`Toast`) sans déclencher la navigation.
- **GestureDetector et onDoubleTap :** Configuré via `SimpleOnGestureListener` et `setOnTouchListener` sur l'icône de profil pour intercepter le double-clic et afficher la boîte de dialogue *À propos*.
- **Intent et startActivity :** Permettent d'effectuer les transitions explicites entre la `MainActivity`, la `DashboardActivity` et les quatre activités de destination.
- **Toast et AlertDialog :** Utilisés respectivement pour les notifications rapides lors des appuis longs et pour les boîtes de dialogue informatives enrichies de liens web cliquables (`Linkify.WEB_URLS` et `LinkMovementMethod.getInstance()`).

## 6. Informations du développeur

- **Développeur :** Hibatallah Essdek
- **Projet :** PresenceManager
- **GitHub :** https://github.com/VOTRE_IDENTIFIANT/PresenceManager

## 7. Structure du projet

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
│   │       │   └── layout/
│   │       │       ├── activity_main.xml
│   │       │       ├── activity_dashboard.xml
│   │       │       ├── activity_groupes.xml
│   │       │       ├── activity_appel.xml
│   │       │       ├── activity_historique.xml
│   │       │       └── activity_statistiques.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
└── README.md
```

## 8. Captures d'écran

### TP01 — Écran d'accueil

![TP01 — Écran d'accueil](screenshots/accueil.png)

### TP02 — Tableau de bord

![TP02 — Tableau de bord](screenshots/img.png)

### TP03 — Navigation

*(Fichier à ajouter dans : `screenshots/navigation.png`)*

### TP03 — À propos

*(Fichier à ajouter dans : `screenshots/a_propos.png`)*

### TP03 — Informations du développeur

*(Fichier à ajouter dans : `screenshots/developpeur.png`)*
