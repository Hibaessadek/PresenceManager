# PrésenceManager

Application Android native développée en **Kotlin** et **XML** destinée à la gestion moderne des présences des stagiaires pour les formateurs.

---

## 📱 Présentation de l'application

**PrésenceManager** est une solution mobile permettant aux formateurs de gérer efficacement la prise de présence, de consulter la liste des groupes, de suivre l'historique des séances et d'analyser les statistiques d'assiduité.

---

## 🚀 Fonctionnalités et Écrans

### 1. Écran d'accueil (TP01)
- **Activité :** `MainActivity` (`activity_main.xml`)
- Interface d'accueil épurée avec le logo de l'application, le titre, la description et la version.
- Bouton **"Commencer l'appel"** (`btnCommencer`) permettant de naviguer vers le tableau de bord via un Intent explicite.

### 2. Tableau de bord (TP02)
- **Activité :** `DashboardActivity` (`activity_dashboard.xml`)
- **En-tête bleu marine :** Titre *"Présence Manager"* en orange, sous-titre *"Tableau de bord"* et icône de profil (`imgProfil`).
- **Section de bienvenue :** Message personnalisé pour le formateur.
- **Grille de cartes d'accès rapide :**
  - 🟣 **Groupes** (`cardGroupes`) : Fond violet clair.
  - 🔵 **Faire l'appel** (`cardAppel`) : Fond bleu clair avec un badge rouge de notification (**1**).
  - 🟢 **Historique** (`cardHistorique`) : Fond vert clair.
  - 🟡 **Statistiques** (`cardStatistiques`) : Fond jaune clair.
- **Pied de page :** Version de l'application (`txtFooterDashboard`).

### 3. Les quatre fonctionnalités (TP03)
- **Groupes** (`GroupesActivity`) : Consultation et sélection des groupes.
- **Faire l'appel** (`AppelActivity`) : Prise de présence en temps réel pour une séance.
- **Historique** (`HistoriqueActivity`) : Consultation des appels passés.
- **Statistiques** (`StatistiquesActivity`) : Analyse du taux de présence.
*(Chaque écran affiche le titre correspondant et la mention "Fonctionnalité en cours de développement").*

---

## 🖱️ Interactions et Événements (TP03)

### Clic simple (Navigation)
- Clic sur **"Commencer l'appel"** (`btnCommencer`) dans l'écran d'accueil → Ouvre le **Tableau de bord** (`DashboardActivity`).
- Clic simple sur l'une des 4 cartes du tableau de bord → Ouvre l'activité correspondante (`GroupesActivity`, `AppelActivity`, `HistoriqueActivity`, `StatistiquesActivity`).

### Appui long (Information rapide / Toast)
- **Appui long sur la carte Groupes** (`cardGroupes`) → Affiche le Toast :  
  `"Groupes : sélectionner ou consulter les groupes"`
- **Appui long sur la carte Faire l'appel** (`cardAppel`) → Affiche le Toast :  
  `"Faire l'appel : démarrer une séance"`
*(L'appui long consomme l'événement et n'élément déclenche pas la navigation).*

### Double-clic (À propos)
- **Double-clic sur l'icône de profil** (`imgProfil`) → Détecté via `GestureDetector` / `SimpleOnGestureListener`. Affiche une boîte de dialogue `AlertDialog` avec :
  - **Titre :** *"À propos de PrésenceManager"*
  - **Message :** *"Application de gestion des présences — Version 1.0"*

### Informations du développeur
- Clic simple sur le texte de version dans le pied de page (`txtFooter` dans `MainActivity` et `txtFooterDashboard` dans `DashboardActivity`) → Affiche une `AlertDialog` avec :
  - Nom de l'application & Version (1.0)
  - Informations du développeur (`NOM_PRENOM`)
  - Lien GitHub cliquable (`Linkify.WEB_URLS` & `LinkMovementMethod.getInstance()`).

---

## 🛠️ Technologies utilisées
- **Langage :** Kotlin
- **Interface Utilisateur :** XML (Android Views, Material Components)
- **IDE :** Android Studio
- **Architecture :** Android SDK Standard (Activities, Intents, Gesture Detectors, AlertDialogs)

---

## 📸 Capture d'écran

![Écran d'accueil](screenshots/accueil.png)

---

## ✍️ Auteur
- **Développeur :** NOM_PRENOM
- **Dépôt GitHub :** https://github.com/VOTRE_IDENTIFIANT/PresenceManager
