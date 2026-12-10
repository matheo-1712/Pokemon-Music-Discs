<div align="center">

# 🎵 Pokémon Music Discs

**Un mod Minecraft (Fabric & NeoForge)** qui ajoute **21 disques de musique** personnalisés inspirés de l'univers Pokémon, craftables en survie.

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
> Tous les disques se craftent de la même façon : **8 Papiers + 1 ingrédient unique** dans une table de craft (recette sans forme — l'ordre des items n'a pas d'importance).

```
[ Papier ] [ Papier ] [ Papier ]
[ Papier ] [INGRÉDIENT] [ Papier ]
[ Papier ] [ Papier ] [ Papier ]
```

### Tableau des recettes

| 🎵 Disque | 🔑 Ingrédient central | 🎨 Thème |
|---|---|---|
| **Elsa Mina Battle** | `minecraft:packed_ice` | ❄️ Électrik / Fée |
| **Red's Theme** | `minecraft:red_dye` | 🔴 Légendaire |
| **Timo's Battle** | `minecraft:white_dye` | ⚪ Combat |
| **Volo, The Seeker** | `minecraft:amethyst_shard` | 💜 Arceus / Hisui |
| **Cynthia Theme** | `minecraft:diamond` | 💎 Championne Sinnoh |
| **Corvault Battle** | `minecraft:echo_shard` | 🩵 Dragon |
| **Diantha's Challenge** | `minecraft:purple_dye` | 🌸 Championne Kalos |
| **DJM Dialga Final Theme** | `minecraft:clock` | 🕐 Légende Temporelle |
| **Final Boss (EV)** | `minecraft:nether_star` | ⭐ Boss Final |
| **Gladion's Battle** | `minecraft:black_dye` | ⚫ Rival Alola |
| **Guzma's Battle** | `minecraft:spider_eye` | 🕷️ Team Skull |
| **Gym Battle (SL)** | `minecraft:blaze_powder` | 🔥 Arène Écarlate/Violet |
| **Gym Battle (EB)** | `minecraft:gold_ingot` | 🟡 Arène Épée/Bouclier |
| **Iris The Champion** | `minecraft:dragon_breath` | 🐉 Championne Unys |
| **Jasmine's Battle** | `minecraft:pink_dye` | ⚙️ Acier |
| **Penny's Battle** | `minecraft:emerald` | 💚 Team Star |
| **Red & Blue's Theme** | `minecraft:lapis_lazuli` | 🔵 Rivaux Légendaires |
| **Team Star Battle** | `minecraft:coal` | ⭐ Team Star |
| **Ultra Necrozma** | `minecraft:glowstone_dust` | ✨ Ultra-Espace |
| **Travis's Battle** | `minecraft:honeycomb` | 🍯 Combat |
| **Zacian Illusion** | `minecraft:prismarine_crystals` | 🧊 Féerique |

---

## 🎵 Liste des musiques

<details>
<summary><b>📜 Voir les 21 musiques disponibles</b></summary>

| # | Nom (FR) | Nom (EN) | ID de l'item |
|---|---|---|---|
| 1 | Elsa Mina Battle | Elsa Mina Battle | `pokemon_disc:elsa_mina_battle` |
| 2 | Thème de Rouge | Red's Theme | `pokemon_disc:red_battle` |
| 3 | Combat de Timo | Timo's Battle | `pokemon_disc:timmy_battle` |
| 4 | Volo, le Chercheur | Volo, The Seeker | `pokemon_disc:volo_battle` |
| 5 | Thème de Cynthia | Cynthia Theme | `pokemon_disc:cynthia_battle` |
| 6 | Corvault en Bataille | Corvault Battle | `pokemon_disc:corvault_battle` |
| 7 | Le Défi de Dianthéa | Diantha's Challenge | `pokemon_disc:dianthea_battle` |
| 8 | DJM Dialga Thème Final | DJM Dialga Final Theme | `pokemon_disc:djm_dialga_final_theme` |
| 9 | Boss Final (EV) | Final Boss (EV) | `pokemon_disc:final_boss_ev` |
| 10 | Combat de Gladio | Gladion's Battle | `pokemon_disc:gladio_battle` |
| 11 | Combat de Guzma | Guzma's Battle | `pokemon_disc:guzma_battle` |
| 12 | Combat d'Arène (SL) | Gym Battle (SL) | `pokemon_disc:gym_battle_sl` |
| 13 | Combat d'Arène (EB) | Gym Battle (EB) | `pokemon_disc:gym_battle_eb` |
| 14 | Iris, la Championne | Iris The Champion | `pokemon_disc:iris_battle` |
| 15 | Combat de Jacinthe | Jasmine's Battle | `pokemon_disc:jacinthe_battle` |
| 16 | Combat de Penny | Penny's Battle | `pokemon_disc:penny_battle` |
| 17 | Thème Rouge & Bleu | Red & Blue's Theme | `pokemon_disc:red_blue_battle` |
| 18 | Combat Team Star | Team Star Battle | `pokemon_disc:teamstar_battle` |
| 19 | Ultra-Necrozma | Ultra Necrozma | `pokemon_disc:ultranecrozma_battle` |
| 20 | Combat de Travis | Travis's Battle | `pokemon_disc:travis_battle` |
| 21 | L'Illusion de Zacian | Zacian Illusion | `pokemon_disc:zacian_illusion` |

</details>

---

## 🗂️ Structure du projet

```
Pokemon-Music-Discs/
├── common/                     # Code et ressources partagés par les deux loaders
│   └── src/main/
│       ├── java/.../PokemonDiscs.java          # Liste des disques + propriétés d'item
│       └── resources/
│           ├── assets/pokemon_disc/
│           │   ├── lang/                       # en_us.json, fr_fr.json
│           │   ├── models/item/                # 21 modèles
│           │   ├── textures/item/              # 21 textures PNG
│           │   ├── sounds.json
│           │   └── sounds/records/             # 21 fichiers .ogg
│           └── data/pokemon_disc/
│               ├── jukebox_song/               # 21 chansons (durée réelle des pistes)
│               └── recipe/                     # 21 recettes
├── fabric/                     # Enregistrement des items via Fabric API
├── neoforge/                   # Enregistrement des items via DeferredRegister
├── gradle/publish.gradle       # Publication Modrinth / CurseForge
└── .github/                    # Workflows build & release
```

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
