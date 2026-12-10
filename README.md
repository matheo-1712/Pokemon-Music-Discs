<div align="center">

# 🎵 Pokémon Music Discs

**Un mod Minecraft (Fabric & NeoForge)** qui ajoute **22 disques de musique** personnalisés inspirés de l'univers Pokémon, craftables en survie.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green?style=for-the-badge&logo=minecraft)](https://minecraft.net)
[![Cobblemon](https://img.shields.io/badge/Compatible-Cobblemon-blue?style=for-the-badge)](https://cobblemon.com)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

🌐 **[English version → README_EN.md](README_EN.md)**

</div>

---

## 📋 Sommaire

- [📦 Installation](#-installation)
- [🎮 Utilisation](#-utilisation)
- [🛠️ Crafts des disques](#️-crafts-des-disques)
- [🎵 Liste des musiques](#-liste-des-musiques)
- [🗂️ Structure du projet](#️-structure-du-projet)
- [⚙️ Compatibilité](#️-compatibilité)
- [❓ Dépannage](#-dépannage)
- [👥 Contributeurs](#-contributeurs)

---

## 📦 Installation

1. Installez **Fabric** (avec [Fabric API](https://modrinth.com/mod/fabric-api)) ou **NeoForge** pour Minecraft **1.21.1**
2. Téléchargez le jar correspondant à votre loader :
   - `pokemon-music-discs-fabric-<version>.jar`
   - `pokemon-music-discs-neoforge-<version>.jar`
3. Placez-le dans le dossier `mods/` de votre instance

> [!IMPORTANT]
> Le mod doit être installé **sur le serveur et sur chaque client** : les items et recettes sont côté serveur, les textures et les sons côté client.

> [!NOTE]
> Le mod remplace l'ancien datapack/resourcepack : retirez-les de vos mondes et de vos resource packs. Les anciens disques (`music_disc_13` modifiés) ne sont **pas** convertis.

### Compiler depuis les sources

```
./gradlew build
```
Les jars sont générés dans `fabric/build/libs/` et `neoforge/build/libs/`.

---

## 🎮 Utilisation

### Utiliser un disque

1. Craftez le disque souhaité (voir la section [Crafts des disques](#️-crafts-des-disques))
2. Faites un **clic droit** sur un **Jukebox** avec le disque
3. La musique se lance 🎶

En créatif, les disques se trouvent dans l'onglet **Outils et utilitaires**. Vous pouvez aussi les obtenir avec :
```
/give @p pokemon_disc:cynthia_battle
```

> [!TIP]
> Vous pouvez interrompre la musique en faisant un **clic droit sur le Jukebox** avec la main vide.

---

## 🛠️ Crafts des disques

> [!NOTE]
> Chaque disque se crafte avec **7 Papiers + l'item de son jeu + son ingrédient** dans une table de craft (recette sans forme — l'ordre des items n'a pas d'importance).

```
[ Papier ] [ Papier ]  [ Papier  ]
[ Papier ] [INGRÉDIENT] [ Papier ]
[ Papier ] [ Papier ]  [ITEM JEU]
```

### Item de chaque jeu

L'item est défini par `item_craft` dans `discs/<jeu>/jeu.json`.

| 🎮 Jeu | 🧶 Item du jeu |
|---|---|
| **DP** (`dp/`) | Laine bleu clair (`minecraft:light_blue_wool`) |
| **XY** (`xy/`) | Laine bleue (`minecraft:blue_wool`) |
| **PDM** (`pdm/`) | Laine cyan (`minecraft:cyan_wool`) |
| **SL** (`sl/`) | Laine orange (`minecraft:orange_wool`) |
| **USUL** (`usul/`) | Laine violette (`minecraft:purple_wool`) |
| **EV** (`ev/`) | Laine rouge (`minecraft:red_wool`) |
| **EB** (`eb/`) | Laine gris clair (`minecraft:light_gray_wool`) |
| **N2B2** (`n2b2/`) | Laine noire (`minecraft:black_wool`) |
| **ROSA** (`rosa/`) | Laine verte (`minecraft:green_wool`) |
| **LPA** (`lpa/`) | Laine blanche (`minecraft:white_wool`) |
| **ZA** (`za/`) | Laine vert clair (`minecraft:lime_wool`) |
| Sans jeu (`autres/`) | — (8 papiers) |


### Tableau des recettes

| 🎵 Disque | 🔑 Ingrédient | 🎨 Thème |
|---|---|---|
| **SL - Combat contre Elsa-Mina** | `minecraft:packed_ice` | ❄️ Électrik / Fée |
| **Combat contre Red** | `minecraft:red_dye` | 🔴 Légendaire |
| **ROSA - Combat contre Timmy** | `minecraft:white_dye` | ⚪ Combat |
| **LPA - Combat contre Percupio** | `minecraft:amethyst_shard` | 💜 Arceus / Hisui |
| **DP - Combat contre Cynthia** | `minecraft:diamond` | 💎 Championne Sinnoh |
| **ZA - Combat contre Corvault** | `minecraft:echo_shard` | 🩵 Dragon |
| **XY - Combat contre Dianthéa** | `minecraft:purple_dye` | 🌸 Championne Kalos |
| **PDM - Combat final contre Dialga** | `minecraft:clock` | 🕐 Légende Temporelle |
| **EV - Boss final** | `minecraft:nether_star` | ⭐ Boss Final |
| **SL - Combat contre Gladio** | `minecraft:black_dye` | ⚫ Rival Alola |
| **SL - Combat contre Guzma** | `minecraft:spider_eye` | 🕷️ Team Skull |
| **SL - Combat de Ligue** | `minecraft:blaze_powder` | 🔥 Ligue Pokémon d’Alola |
| **EB - Combat contre un Champion d'Arène** | `minecraft:gold_ingot` | 🟡 Arène Épée/Bouclier |
| **N2B2 - Combat contre Iris** | `minecraft:dragon_breath` | 🐉 Championne Unys |
| **ZA - Combat contre Violine** | `minecraft:pink_dye` | ⚙️ Acier |
| **EV - Combat contre Pania** | `minecraft:emerald` | 💚 Team Star |
| **SL - Combat contre Red et Blue** | `minecraft:lapis_lazuli` | 🔵 Rivaux Légendaires |
| **EV - Combat contre la Team Star** | `minecraft:coal` | ⭐ Team Star |
| **USUL - Combat contre Ultra-Necrozma** | `minecraft:glowstone_dust` | ✨ Ultra-Espace |
| **EB - Combat contre Travis** | `minecraft:honeycomb` | 🍯 Combat |
| **EB - Illusion de Zacian** | `minecraft:prismarine_crystals` | 🧊 Féerique |
| **DP - Forêt de Vestigion** | `minecraft:oak_sapling` | 🌳 Forêt Sinnoh |

---

## 🎵 Liste des musiques

<details>
<summary><b>📜 Voir les 22 musiques disponibles</b></summary>

| # | Nom (FR) | Nom (EN) | ID de l'item |
|---|---|---|---|
| 1 | SL - Combat contre Elsa-Mina | SM - Battle! Lusamine | `pokemon_disc:elsa_mina_battle` |
| 2 | Combat contre Red | Battle! Red | `pokemon_disc:red_battle` |
| 3 | ROSA - Combat contre Timmy | ORAS - Battle! Wally | `pokemon_disc:timmy_battle` |
| 4 | LPA - Combat contre Percupio | PLA - Battle! Volo | `pokemon_disc:volo_battle` |
| 5 | DP - Combat contre Cynthia | DP - Battle! Cynthia | `pokemon_disc:cynthia_battle` |
| 6 | ZA - Combat contre Corvault | ZA - Battle! Corbeau | `pokemon_disc:corvault_battle` |
| 7 | XY - Combat contre Dianthéa | XY - Battle! Diantha | `pokemon_disc:dianthea_battle` |
| 8 | PDM - Combat final contre Dialga | PMD - Dialga's Fight to the Finish! | `pokemon_disc:djm_dialga_final_theme` |
| 9 | EV - Boss final | SV - Final Boss | `pokemon_disc:final_boss_ev` |
| 10 | SL - Combat contre Gladio | SM - Battle! Gladion | `pokemon_disc:gladio_battle` |
| 11 | SL - Combat contre Guzma | SM - Battle! Guzma | `pokemon_disc:guzma_battle` |
| 12 | SL - Combat de Ligue | SM - League Battle | `pokemon_disc:gym_battle_sl` |
| 13 | EB - Combat contre un Champion d'Arène | SwSh - Battle! Gym Leader | `pokemon_disc:gym_battle_eb` |
| 14 | N2B2 - Combat contre Iris | B2W2 - Battle! Iris | `pokemon_disc:iris_battle` |
| 15 | ZA - Combat contre Violine | ZA - Battle! Jacinthe | `pokemon_disc:jacinthe_battle` |
| 16 | EV - Combat contre Pania | SV - Battle! Penny | `pokemon_disc:penny_battle` |
| 17 | SL - Combat contre Red et Blue | SM - Battle! Red & Blue | `pokemon_disc:red_blue_battle` |
| 18 | EV - Combat contre la Team Star | SV - Battle! Team Star | `pokemon_disc:teamstar_battle` |
| 19 | USUL - Combat contre Ultra-Necrozma | USUM - Battle! Ultra Necrozma | `pokemon_disc:ultranecrozma_battle` |
| 20 | EB - Combat contre Travis | SwSh - Battle! Bede | `pokemon_disc:travis_battle` |
| 21 | EB - Illusion de Zacian | SwSh - Zacian Illusion | `pokemon_disc:zacian_illusion` |
| 22 | DP - Forêt de Vestigion | DP - Eterna Forest | `pokemon_disc:eterna_forest` |

</details>

---

## 🗂️ Structure du projet

```
Pokemon-Music-Discs/
├── discs/                          # Les disques : un dossier par jeu, puis un par disque
│   ├── texture.png                 # Texture par défaut de tous les disques
│   ├── sl/
│   │   ├── jeu.json                # Préfixe du jeu par langue + item de craft du jeu
│   │   ├── texture.png             # Facultatif : texture par défaut des disques du jeu
│   │   ├── gladio_battle/          # Nom du dossier = ID du disque
│   │   │   ├── disque.json         # Titre, ingrédient du craft
│   │   │   ├── musique.ogg         # Piste en mono
│   │   │   ├── texture.png         # Facultatif : texture 16×16 du disque
│   │   │   └── source.flac         # Facultatif : piste d'origine (non versionnée)
│   │   └── guzma_battle/ …
│   ├── ev/ …
│   └── autres/                     # Disques sans jeu (préfixe vide)
├── common/                         # Code partagé par les deux loaders
├── fabric/                         # Enregistrement via Fabric API
├── neoforge/                       # Enregistrement via DeferredRegister
├── gradle/discs.gradle             # Génère items, sons, recettes, traductions… depuis discs/
├── gradle/publish.gradle           # Publication Modrinth / CurseForge
├── tools/convertir-mono.ps1        # Conversion audio (source.* → musique.ogg mono)
├── .run/                           # Raccourcis IntelliJ
└── .github/                        # Workflows build & release
```

### ➕ Ajouter un disque

1. Crée son dossier dans celui de son jeu, par exemple `discs/ev/nemona_battle/`. Le nom du dossier devient l'ID de l'item (`pokemon_disc:nemona_battle`).
2. Mets-y :
   - `texture.png` (facultatif) : la texture 16×16. Sans elle, le disque prend `discs/<jeu>/texture.png`, sinon `discs/texture.png`.
   - `disque.json` :
     ```json
     {
       "title": { "en_us": "Battle! Nemona", "fr_fr": "Combat contre Menzi" },
       "ingredient": "minecraft:diamond"
     }
     ```
   - la musique : soit directement `musique.ogg` **en mono**, soit la piste d'origine nommée `source.mp3` (ou `.flac`, `.wav`…), puis lance `.\tools\convertir-mono.ps1` pour créer `musique.ogg`.
3. Compile : `./gradlew build`

Tout le reste est généré : l'item, le son, la chanson (durée lue dans le .ogg), la recette (7 papiers + l'item du jeu + l'ingrédient), les traductions et le tag `c:music_discs`. Le titre affiché reçoit automatiquement le préfixe du jeu dans chaque langue : « EV - Combat contre Menzi », « SV - Battle! Nemona ».

- **Nouveau jeu** : crée `discs/<jeu>/jeu.json` :
  ```json
  { "prefixe": { "en_us": "SV", "fr_fr": "EV" }, "item_craft": "minecraft:red_wool" }
  ```
  `item_craft` est facultatif : sans lui, les disques du jeu se craftent avec 8 papiers.
- **Ingrédients** : deux disques d'un même jeu doivent avoir des ingrédients différents ; le build refuse deux recettes identiques.
- **Signal du comparateur** : facultatif, ajoute `"comparator_output": 1` à 15 dans `disque.json`.
- **Changer une musique** : remplace `source.*` puis relance le script ; il ne reconvertit que les sources plus récentes que leur `musique.ogg`. Le build refuse les pistes stéréo, qui s'entendraient partout dans le monde.

### ⌨️ Raccourcis IntelliJ

Le dossier `.run/` ajoute à IntelliJ, dans le menu des configurations (dossier **Pokemon Discs**) :

| Raccourci | Tâche Gradle | Rôle |
|---|---|---|
| Convertir les musiques (mono) | `convertirMusiques` | Convertit les `source.*` en `musique.ogg` mono |
| Générer les disques | `:common:generateDiscs` | Régénère les ressources depuis `discs/` |
| Compiler le mod | `build` | Construit les jars Fabric et NeoForge |
| Lancer le jeu (NeoForge) | `:neoforge:runClient` | Client de test NeoForge |
| Lancer le jeu (Fabric) | `:fabric:runClient` | Client de test Fabric |
| Vérifier les jars | `verifierJars` | Construit puis vérifie les jars comme la CI |
| Nettoyer | `clean` | Supprime les fichiers de build |

---

## ⚙️ Compatibilité

| Critère | Valeur |
|---|---|
| **Version Minecraft** | `1.21.1` |
| **Loader** | Fabric (+ Fabric API) / NeoForge |
| **Java** | 21 |

---

## ❓ Dépannage

<details>
<summary><b>🔇 La musique ne se lance pas</b></summary>

1. Vérifiez que le mod est aussi installé **côté client**
2. Vérifiez le volume **Jukebox/Blocs musicaux** dans Options → Musique et sons
3. Testez avec `/playsound pokemon_disc:music_disc.corvault_battle record @p`

</details>

<details>
<summary><b>🧩 Les crafts n'apparaissent pas</b></summary>

1. Vérifiez que le mod est installé **côté serveur**
2. Consultez les logs : `logs/latest.log` (cherchez `pokemon_disc`)

</details>

---

## 👥 Contributeurs

<div align="center">

|                                             Avatar                                              |      Name       |     Role     |
|:-----------------------------------------------------------------------------------------------:|:---------------:|:------------:|
| <img src="https://github.com/matheo-1712.png" width="64" height="64" style="border-radius:50%"> | **matheo-1712** | ⚙️ Developer |


</div>

> [!NOTE]
> Envie de contribuer ? N'hésitez pas à ouvrir une pull request ou à suggérer de nouvelles musiques Pokémon !

---

<div align="center">

🌐 [English README](README_EN.md) · 📂 [Structure du projet](#️-structure-du-projet) · 🔝 [Retour en haut](#-pokémon-music-discs)

</div>
