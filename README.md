# AoT Explorer

Application Android (Kotlin + Jetpack Compose) qui explore l'univers de
*L'Attaque des Titans* en consommant l'API REST publique
[Attack on Titan API](https://api.attackontitanapi.com/).

Projet final du module **Développement Android — Kotlin** (EPSI).

**trinôme : Soufiane Rafiq & Honoré Avekor hamza chebbi.**

---

## Fonctionnalités

### Demandées
- **Liste des personnages** : `LazyColumn` de cartes (image Coil + nom + statut), cliquables.
- **Écran de détail** : image, alias, espèce, genre, âge, taille, lieu de naissance,
  résidence, statut, occupation, régiment et rôles. Les champs absents s'affichent
  « Inconnu ». Bouton retour.
- **Architecture MVVM** : `ViewModel` + `StateFlow`, l'UI observe et se recompose.
- **États d'UI** : `sealed interface UiState` → `Loading` (spinner) / `Success` /
  `Error` (message + bouton « Réessayer »).
- **Réseau** : Retrofit + Kotlinx Serialization + OkHttp.
- **Navigation** : Navigation Compose, l'id du personnage est passé en argument.

### Bonus (tous implémentés)
- **Barre de recherche** par nom (state hoisting, filtrage en temps réel).
- **Filtres par statut** (chips : Tous / En vie / Décédés / Inconnu).
- **Pagination au scroll** (l'API renvoie 20 personnages par page).
- **Onglet Titans** : la liste des 9 Titans (nom, taille, pouvoirs, porteur actuel).
- **Thème sombre** soigné (palette « Bataillon d'exploration »), suit le réglage système.

---

## Architecture

```
com.epsi.aotexplorer
├── MainActivity.kt              # point d'entrée, applique le thème + la navigation
├── model/                       # data classes @Serializable + UiState + StatusFilter
│   └── serializers/             # serializers tolérants (string-ou-liste, string-ou-nombre)
├── network/                     # ApiService (Retrofit) + RetrofitClient (singleton)
├── util/                        # ErrorMapper (exceptions → messages FR)
├── viewmodel/                   # CharacterViewModel, CharacterDetailViewModel, TitanViewModel
├── navigation/                  # Routes + AppNavigation (NavHost + bottom bar)
└── ui/
    ├── theme/                   # Color, Type, Theme
    ├── components/              # CharacterCard, TitanCard, StatusBadge, LoadingView, ErrorView
    ├── CharacterListScreen.kt
    ├── CharacterDetailScreen.kt
    └── TitanListScreen.kt
```

Le flux est unidirectionnel : l'écran appelle des méthodes du `ViewModel`, qui met à
jour un `StateFlow<UiState<…>>` ; l'écran collecte cet état et se recompose.

---

## Stack technique

| Élément          | Choix                                             |
|------------------|---------------------------------------------------|
| Langage          | Kotlin 1.9.24                                      |
| UI               | Jetpack Compose (BOM 2024.06) + Material 3        |
| Architecture     | MVVM + StateFlow + Coroutines                     |
| Navigation       | Navigation Compose 2.7.7                          |
| Réseau           | Retrofit 2.11 + Kotlinx Serialization + OkHttp    |
| Images           | Coil 2.7                                           |
| Build            | AGP 8.5.2 / Gradle 8.9                             |
| SDK              | compileSdk/targetSdk 34, minSdk 24                |

---

## Points d'attention techniques

- **Serializers tolérants** : l'API renvoie parfois un champ tantôt en chaîne, tantôt
  en tableau (`alias`, `species`, `roles`) → `StringOrListSerializer` ; et des scalaires
  tantôt nombre, tantôt chaîne (`age`, `height`) → `FlexibleStringSerializer`. La config
  JSON utilise `ignoreUnknownKeys`, `isLenient`, `coerceInputValues`, `explicitNulls = false`
  pour ne jamais planter sur une réponse inattendue.
- **Permission INTERNET** déclarée dans le manifeste (sans elle, tous les appels échouent).
- **Pagination** : détectée via `derivedStateOf` sur l'état du `LazyColumn`. Une page qui
  échoue ne vide pas la liste déjà affichée. Les doublons d'id sont filtrés.
- **Compose Compiler 1.5.14** est aligné sur Kotlin 1.9.24 (défini via `composeOptions`,
  sans le plugin `kotlin.plugin.compose` réservé à Kotlin 2.0+).
- **Icône de lancement** : monogramme original, pas le logo du Bataillon d'exploration
  (droits d'auteur).

---

## Compiler et lancer

### Pré-requis
- Android Studio (Koala 2024.1.1 ou plus récent)
- JDK 17
- SDK Android 34

### Avec Android Studio
1. *File → Open…* et sélectionner le dossier `AoTExplorer`.
2. Laisser Gradle se synchroniser (télécharge les dépendances).
3. Choisir un émulateur (API 24+) ou un appareil physique.
4. *Run ▶*.

### En ligne de commande
```bash
./gradlew assembleDebug      # construit l'APK debug
./gradlew installDebug       # installe sur l'appareil/émulateur connecté
```

> Un appareil avec accès Internet est nécessaire (l'app consomme une API distante).

---

## Mettre en ligne sur GitHub (rappel)

```bash
git init
git add .
git commit -m "AoT Explorer — projet final Android Kotlin"
git branch -M main
git remote add origin <URL_DU_DEPOT>
git push -u origin main
```

Pensez à rendre le dépôt **public** pour le rendu.
