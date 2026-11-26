# PresenceManager

Application Android native développée en Kotlin et XML destinée à la gestion moderne des présences des stagiaires par les formateurs.

---

## 1. Présentation générale du projet

PresenceManager est une application mobile conçue pour accompagner les formateurs dans la gestion quotidienne de leurs cours et de leurs séances de présence.

L'application permet d'accéder aux groupes, d'effectuer la prise de présence des stagiaires, de consulter l'historique des séances et de visualiser les statistiques d'assiduité à travers une interface intuitive et organisée.

Ce projet est réalisé progressivement dans le cadre des travaux pratiques **TP01**, **TP02**, **TP03**, **TP04**, **TP05** et du cours **RecyclerView** du module M203.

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
│   │       │   ├── Groupe.kt
│   │       │   ├── GroupeAdapter.kt
│   │       │   ├── StagiairesActivity.kt
│   │       │   ├── Stagiaire.kt
│   │       │   ├── StagiaireAdapter.kt
│   │       │   ├── AppelActivity.kt
│   │       │   ├── HistoriqueActivity.kt
│   │       │   └── StatistiquesActivity.kt
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_dashboard.xml
│   │       │   │   ├── activity_groupes.xml
│   │       │   │   ├── activity_stagiaires.xml
│   │       │   │   ├── item_groupe.xml
│   │       │   │   └── item_stagiaire.xml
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

### Cours M203 — Liste des stagiaires avec RecyclerView

#### Présentation
Mise en œuvre du composant haute performance `RecyclerView` pour afficher dynamiquement la liste des stagiaires dans `StagiairesActivity` selon les étapes du cours (pages 36 à 51).

#### Fonctionnalités
1. **Dépendance Gradle :** Ajout de `implementation("androidx.recyclerview:recyclerview:1.3.2")` dans `app/build.gradle.kts`.
2. **Modèle de données `Stagiaire.kt` :** `data class Stagiaire(val matricule: String, val nom: String, var present: Boolean)`.
3. **Layout d'élément `item_stagiaire.xml` :** Disposition horizontale avec `txtNom` et `txtMatricule` empilés verticalement à gauche et `txtEtat` ("Présent" en vert ou "Absent" en rouge) à droite.
4. **Adaptateur `StagiaireAdapter.kt` :**
   - Hérite de `RecyclerView.Adapter<StagiaireAdapter.Holder>()`.
   - Implémente `onCreateViewHolder`, `onBindViewHolder`, `getItemCount`.
   - Clic sur une ligne (`itemView`) affichant le nom du stagiaire dans un `Toast` avec vérification de `holder.bindingAdapterPosition != RecyclerView.NO_POSITION`.
   - Méthodes d'action : `ajouter()`, `supprimer()`, `modifierPresence()`, `tousPresents()` avec notifications ciblées (`notifyItemInserted`, `notifyItemRemoved`, `notifyItemChanged`).
5. **Activité `StagiairesActivity.kt` :**
   - Configure `RecyclerView` avec `LinearLayoutManager(this)`.
   - Accessible depuis la carte *"Faire l'appel"* (`cardAppel`) du tableau de bord.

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

Les TP01 à TP05 et le cours **RecyclerView** ont permis de développer progressivement une application Android native complète avec Kotlin et XML Views.
