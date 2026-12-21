# PresenceManager

Application Android native développée en Kotlin et XML destinée à la gestion moderne des présences des stagiaires par les formateurs.

---

## 1. Présentation générale du projet

PresenceManager est une solution mobile complète conçue pour accompagner les formateurs dans la gestion quotidienne de leurs cours et de leurs séances de présence.

L'application permet d'accéder aux groupes, d'effectuer la prise de présence des stagiaires, de consulter l'historique des séances et de visualiser les statistiques d'assiduité à travers une interface intuitive et organisée.

Ce projet est réalisé progressivement dans le cadre des travaux pratiques **TP01** à **TP08** du module M203.

---

## 2. Objectifs du projet

- Concevoir des interfaces utilisateur modernes avec XML.
- Utiliser Kotlin pour programmer les fonctionnalités de l'application.
- Gérer la navigation entre les activités avec les `Intent` explicites.
- Implémenter les événements utilisateur : clic simple (`OnClickListener`), appui long (`OnLongClickListener`) et double-clic (`GestureDetector`).
- Utiliser les boîtes de dialogue `AlertDialog`.
- Découvrir la Contextual Action Bar (`CAB`) et le `PopupMenu`.
- Utiliser le composant `ListView` et comparer les adaptateurs (`ArrayAdapter` et `BaseAdapter` avec le patron `ViewHolder`).
- Implémenter le composant performant `RecyclerView` avec son `LayoutManager` et son adaptateur personnalisé (`StagiaireAdapter`).
- Centraliser les couleurs (`colors.xml`), textes (`strings.xml`), et créer des styles réutilisables (`TitleStyle`, Material Design - TP07).
- Créer une vue sur mesure réutilisable sur Canvas avec dessin d'anneau et d'arc de cercle interactifs (`ProgressionView` - TP08).
- Organiser le projet et ses ressources pour faciliter sa maintenance.

---

## 3. Technologies utilisées

- **IDE :** Android Studio
- **Langage de programmation :** Kotlin
- **Interface graphique :** XML (Android Views, Material Components, Canvas 2D)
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
│   │       │   ├── Groupe.kt
│   │       │   ├── GroupeAdapter.kt
│   │       │   ├── StagiairesActivity.kt
│   │       │   ├── Stagiaire.kt
│   │       │   ├── StagiaireAdapter.kt
│   │       │   ├── AppelActivity.kt
│   │       │   ├── HistoriqueActivity.kt
│   │       │   ├── StatistiquesActivity.kt
│   │       │   └── ProgressionView.kt
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_dashboard.xml
│   │       │   │   ├── activity_groupes.xml
│   │       │   │   ├── activity_stagiaires.xml
│   │       │   │   ├── activity_statistiques.xml
│   │       │   │   ├── item_groupe.xml
│   │       │   │   └── item_stagiaire.xml
│   │       │   ├── menu/
│   │       │   └── values/
│   │       │       ├── colors.xml
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── screenshots/
│   ├── TP1/
│   │   └── accueil.png
│   ├── TP2/
│   │   └── dashboard.png
│   ├── TP3/
│   │   └── dashboard.png
│   ├── TP4/
│   │   └── tp04_dashboard.png
│   └── TP5/
│       └── tp05_groupes.png
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 5. Travaux pratiques et fonctionnalités réalisés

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
- **Faire l'appel** (`cardAppel`) : accès à la prise de présence et liste des stagiaires.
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

#### Capture d'écran
![TP03 - Tableau de bord](screenshots/TP3/dashboard.png)

---

### TP04 – Menus contextuels : CAB et PopupMenu

#### Présentation
Ce TP consiste à ajouter deux boutons indépendants au tableau de bord afin de découvrir la Contextual Action Bar et le menu flottant `PopupMenu`.

#### Fonctionnalités
1. **Contextual Action Bar (CAB) :**
   - Le bouton `btnCab` déclenche une barre d'actions contextuelle avec `startSupportActionMode()`.
   - Le menu `menu_cab_dashboard.xml` contient deux actions : *"Afficher"* (`AlertDialog`) et *"Terminer"* (`mode.finish()`).
2. **PopupMenu :**
   - Le bouton `btnPopup` affiche un menu flottant à l'aide de `PopupMenu`.
   - Le menu `menu_popup_dashboard.xml` contient deux actions : *"Ouvrir Groupes"* (navigation `GroupesActivity`) et *"Informations"* (dialogue développeur).

#### Capture d'écran
![TP04 - Tableau de bord](screenshots/TP4/tp04_dashboard.png)

---

### TP05 – Liste des groupes (ListView & Adaptateurs)

#### Présentation
Ce TP intègre l'utilisation d'un composant `ListView` dans `GroupesActivity` pour comparer l'utilisation de `ArrayAdapter` (liste simple) et de `BaseAdapter` personnalisé avec le patron de conception `ViewHolder`.

#### Fonctionnalités
1. **Mode ArrayAdapter :**
   - Liste simple de noms de groupes (`DEVAM201` à `DEVAM210`).
   - Layout standard `android.R.layout.simple_list_item_1`.
   - Clic sur un groupe : affichage d'un `Toast` contenant le nom du groupe.
2. **Mode BaseAdapter :**
   - Classe modèle `Groupe.kt` (`nom: String`, `effectif: Int`).
   - Adapter personnalisé `GroupeAdapter.kt` héritant de `BaseAdapter`.
   - Implémentation du recyclage avec `convertView` et le patron `ViewHolder`.
   - Layout personnalisé `item_groupe.xml` avec icône, nom du groupe et effectif.
   - Clic sur un groupe : affichage d'une `AlertDialog` d'information avec le nom et l'effectif du groupe.

#### Capture d'écran
![TP05 - Liste des groupes](screenshots/TP5/tp05_groupes.png)

---

### TP07 — Ressources, styles et Material Design

#### Présentation
Intégration de la charte graphique Material Design, centralisation des ressources et réutilisation des styles dans l'application.

#### Fonctionnalités
1. **Centralisation des couleurs :** Déclaration centralisée dans `colors.xml` (`primary_dark`, `primary_orange`, `accent_red`, etc.).
2. **Ressources textuelles :** Textes et libellés enregistrés dans `strings.xml`.
3. **Style réutilisable :** Création du style `TitleStyle` appliqué aux titres de l'application.
4. **Composants Material Components :**
   - `MaterialCardView` affichant l'intitulé *"Groupes"* et le nombre *"4"*.
   - `MaterialButton` rouge intitulé *"Valider l'appel"* (`btnValiderAppelTp07`).

---

### TP08 — Canvas et Vue Personnalisée (ProgressionView)

#### Présentation
Création d'un composant graphique sur mesure dessiné sur `Canvas` et intégré dans l'écran de statistiques (`StatistiquesActivity`).

#### Fonctionnalités
1. **Classe personnalisée `ProgressionView.kt` :** Hérite de `android.view.View`.
2. **Trois objets Paint dédiés :**
   - `paintAnneauGris` : Anneau de fond.
   - `paintArcBleu` : Arc de cercle représentant le pourcentage de progression.
   - `paintTexte` : Texte du pourcentage affiché au centre de la vue.
3. **Mise à jour dynamique :**
   - Méthode `setProgressionValeur(valeur: Int)` appelant `invalidate()`.
   - Deux boutons interactifs (`+10 %` et `-10 %`) permettant de tester les variations en temps réel entre 0 %, 75 % et 100 %.

---

## 6. Galerie des captures d'écran

| Travail pratique / Cours | Intitulé de la capture | Fichier image | Statut |
| :--- | :--- | :--- | :--- |
| **TP01** | Écran d'accueil | `screenshots/TP1/accueil.png` | Disponible |
| **TP02** | Tableau de bord | `screenshots/TP2/dashboard.png` | Disponible |
| **TP03** | Tableau de bord TP03 | `screenshots/TP3/dashboard.png` | Disponible |
| **TP04** | Tableau de bord principal | `screenshots/TP4/tp04_dashboard.png` | Disponible |
| **TP05** | Liste des groupes | `screenshots/TP5/tp05_groupes.png` | Disponible |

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

---

## 9. Conclusion

Les TP01 à TP08 ont permis de développer progressivement une application Android native complète, moderne et structurée avec Kotlin et XML Views.
