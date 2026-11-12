# PresenceManager

Application Android native développée en Kotlin et XML destinée à la gestion moderne des présences des stagiaires par les formateurs.

---

## 1. Présentation générale du projet

PresenceManager est une application mobile conçue pour accompagner les formateurs dans la gestion quotidienne de leurs cours et de leurs séances de présence.

L'application permet d'accéder aux groupes, d'effectuer la prise de présence, de consulter l'historique des séances et de visualiser les statistiques d'assiduité à travers une interface intuitive et organisée.

Ce projet est réalisé progressivement dans le cadre des travaux pratiques **TP01**, **TP02**, **TP03** et **TP04** du module M203.

---

## 2. Objectifs du projet

- Concevoir des interfaces utilisateur modernes avec XML.
- Utiliser Kotlin pour programmer les fonctionnalités de l'application.
- Gérer la navigation entre les activités avec les `Intent` explicites.
- Implémenter les événements utilisateur : clic simple (`OnClickListener`), appui long (`OnLongClickListener`) et double-clic (`GestureDetector`).
- Utiliser les boîtes de dialogue `AlertDialog`.
- Découvrir la Contextual Action Bar (`CAB`) et le `PopupMenu`.
- Organiser le projet et ses ressources pour faciliter sa maintenance.

---

## 3. Technologies utilisées

- **IDE :** Android Studio
- **Langage de programmation :** Kotlin
- **Interface graphique :** XML (Android Views et Material Components)
- **Gestionnaire de dépendances :** Gradle
- **Version de contrôle :** Git
- **Hébergement du projet :** GitHub
- **Plateforme :** Android SDK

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
│   │       │   ├── layout/
│   │       │   ├── menu/
│   │       │   └── values/
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── screenshots/
│   ├── TP1/
│   │   └── accueil.png
│   ├── TP2/
│   │   └── dashboard.png
│   ├── TP3/
│   │   ├── dashboard.png
│   │   ├── navigation.png (à ajouter)
│   │   ├── a_propos.png (à ajouter)
│   │   └── developpeur.png (à ajouter)
│   └── TP4/
│       ├── cab.png (à ajouter)
│       └── popup.png (à ajouter)
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 5. Travaux pratiques réalisés

### TP01 — Écran d'accueil

#### Présentation
Création de l'écran d'accueil de l'application PrésenceManager.

#### Fonctionnalités
- Affichage du logo et de l'identité visuelle de l'application.
- Présentation du titre et de la description.
- Bouton *"Commencer l'appel"* (`btnCommencer`).
- Pied de page affichant la version de l'application (`txtFooter`).

#### Capture d'écran
![TP01 - Écran d'accueil](screenshots/TP1/accueil.png)

---

### TP02 — Tableau de bord

#### Présentation
Création du tableau de bord permettant d'accéder aux différentes fonctionnalités de l'application.

#### Fonctionnalités
Le tableau de bord contient quatre cartes :
- **Groupes** (`cardGroupes`) : accès à la gestion des groupes.
- **Faire l'appel** (`cardAppel`) : accès à la prise de présence, avec badge de notification.
- **Historique** (`cardHistorique`) : consultation de l'historique des séances.
- **Statistiques** (`cardStatistiques`) : consultation des statistiques d'assiduité.

L'interface comporte également un en-tête avec l'icône de profil et un pied de page affichant la version (`txtFooterDashboard`).

#### Capture d'écran
![TP02 - Tableau de bord](screenshots/TP2/dashboard.png)

---

### TP03 — Navigation et gestion des événements

#### Présentation
Ce TP consiste à programmer les interactions utilisateur en Kotlin tout en conservant les interfaces réalisées dans les TP01 et TP02.

#### Fonctionnalités réalisées
- **Clic simple — `OnClickListener` :**
  - Le bouton `btnCommencer` permet d'accéder au tableau de bord.
  - Chaque carte ouvre son activité correspondante avec un `Intent` explicite et `startActivity()`.
- **Appui long — `OnLongClickListener` :**
  - Un appui long sur `cardGroupes` affiche un message `Toast`.
  - Un appui long sur `cardAppel` affiche également un message `Toast`.
  - L'appui long ne déclenche pas la navigation.
- **Double-clic — `GestureDetector` :**
  - Le double-clic sur `imgProfil` déclenche une boîte de dialogue *"À propos de PrésenceManager"*.
  - La boîte affiche le nom de l'application et sa version.
- **Informations du développeur :**
  - Le clic sur `txtFooter` dans `MainActivity` affiche les informations du développeur.
  - Le clic sur `txtFooterDashboard` dans `DashboardActivity` affiche les mêmes informations.
  - Le dialogue contient le nom du développeur et un lien GitHub cliquable grâce à `Linkify` et `LinkMovementMethod`.

#### Captures d'écran
![TP03 - Tableau de bord](screenshots/TP3/dashboard.png)  
*(Capture à ajouter : `screenshots/TP3/navigation.png`)*  
*(Capture à ajouter : `screenshots/TP3/a_propos.png`)*  
*(Capture à ajouter : `screenshots/TP3/developpeur.png`)*  

---

### TP04 — Menus contextuels : CAB et PopupMenu

#### Présentation
Ce TP consiste à ajouter deux boutons indépendants au tableau de bord afin de découvrir la Contextual Action Bar et le menu flottant `PopupMenu`. Les quatre cartes du tableau de bord conservent leur apparence et leurs événements du TP03.

#### 1. Contextual Action Bar (CAB)
Le bouton `btnCab` déclenche une barre d'actions contextuelle avec `startSupportActionMode()`.

Le menu `menu_cab_dashboard.xml` contient deux actions :
- **Afficher** (`action_afficher`) : affiche une boîte de dialogue `AlertDialog` avec un message de confirmation et un bouton OK.
- **Terminer** (`action_terminer`) : ferme la barre contextuelle avec `mode.finish()`.

#### 2. PopupMenu
Le bouton `btnPopup` affiche un menu flottant à l'aide de la classe `PopupMenu`.

Le menu `menu_popup_dashboard.xml` contient deux actions :
- **Ouvrir Groupes** (`action_ouvrir_groupes`) : ouvre `GroupesActivity` avec un `Intent` explicite.
- **Informations** (`action_informations`) : affiche une boîte de dialogue avec un bouton OK.

#### Captures d'écran
*(Capture à ajouter : `screenshots/TP4/cab.png`)*  
*(Capture à ajouter : `screenshots/TP4/popup.png`)*  

---

## 6. Galerie des captures d'écran

Les captures d'écran des TP01, TP02, TP03 et TP04 sont organisées séparément afin d'éviter les doublons.

| Travail pratique | Intitulé de la capture | Fichier image | Statut |
| :--- | :--- | :--- | :--- |
| **TP01** | Écran d'accueil | `screenshots/TP1/accueil.png` | Disponible |
| **TP02** | Tableau de bord | `screenshots/TP2/dashboard.png` | Disponible |
| **TP03** | Tableau de bord TP03 | `screenshots/TP3/dashboard.png` | Disponible |
| **TP03** | Navigation vers une activité | `screenshots/TP3/navigation.png` | À ajouter |
| **TP03** | Boîte À propos | `screenshots/TP3/a_propos.png` | À ajouter |
| **TP03** | Informations du développeur | `screenshots/TP3/developpeur.png` | À ajouter |
| **TP04** | Contextual Action Bar (CAB) | `screenshots/TP4/cab.png` | À ajouter |
| **TP04** | Menu PopupMenu | `screenshots/TP4/popup.png` | À ajouter |

---

## 7. Installation et exécution

### Prérequis
- Android Studio Ladybug ou version ultérieure.
- JDK compatible avec la version Gradle du projet.
- Android SDK correspondant à la configuration du projet.
- Émulateur Android ou appareil physique compatible.

### Étapes d'installation
1. Cloner le dépôt GitHub :
   ```bash
   git clone https://github.com/Hibaessadek/PresenceManager.git
   ```
2. Ouvrir le dossier `PresenceManager` dans Android Studio.
3. Synchroniser le projet avec Gradle.
4. Démarrer un émulateur Android ou connecter un appareil physique.
5. Cliquer sur **Run 'app'** pour exécuter l'application.

---

## 8. Informations du développeur

- **Nom et prénom :** Hiba Essadek
- **Username GitHub :** Hibaessadek
- **Profil GitHub :** https://github.com/Hibaessadek
- **Dépôt du projet :** https://github.com/Hibaessadek/PresenceManager

### Collaborateur GitHub
Adresse à ajouter comme collaborateur du dépôt :
`nev.dev.cmc@gmail.com`

L'accès au dépôt doit être vérifié dans les paramètres GitHub, section *Collaborators*.

---

## 9. Vérification et tests

### Tests du TP03
- [x] Vérifier le passage de l'écran d'accueil au tableau de bord.
- [x] Tester les quatre cartes et leurs activités respectives.
- [x] Tester les appuis longs sur *Groupes* et *Faire l'appel*.
- [x] Tester le double-clic sur l'icône du profil.
- [x] Tester les informations du développeur depuis les deux pieds de page.

### Tests du TP04
- [x] Cliquer sur CAB et vérifier l'affichage de la barre contextuelle.
- [x] Tester l'action *Afficher* et fermer le dialogue avec OK.
- [x] Tester l'action *Terminer*.
- [x] Cliquer sur Pop-up et vérifier l'affichage du menu flottant.
- [x] Tester *Informations* et *Ouvrir Groupes*.
- [x] Vérifier que les quatre cartes conservent leurs fonctionnalités et que les deux menus sont indépendants.

---

## 10. Conclusion

Les TP01, TP02, TP03 et TP04 ont permis de développer progressivement une application Android native avec Kotlin et XML.

Le projet met en pratique la création d'interfaces, la navigation entre activités, la gestion des événements utilisateur, les boîtes de dialogue et les menus contextuels.

L'ensemble constitue une première base fonctionnelle pour une application de gestion des présences, qui pourra être enrichie dans les prochains travaux pratiques.
