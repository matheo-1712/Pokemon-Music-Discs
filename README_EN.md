<div align="center">

# 🎵 Pokémon Music Discs

**A Minecraft mod (Fabric & NeoForge)** that adds **21 custom music discs** inspired by the Pokémon universe, all craftable in survival mode.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green?style=for-the-badge&logo=minecraft)](https://minecraft.net)
[![Cobblemon](https://img.shields.io/badge/Compatible-Cobblemon-blue?style=for-the-badge)](https://cobblemon.com)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

🌐 **[Version française → README.md](README.md)**

</div>

---

## 📋 Table of Contents

- [📦 Installation](#-installation)
- [🎮 Usage](#-usage)
- [🛠️ Crafting Recipes](#️-crafting-recipes)
- [🎵 Music List](#-music-list)
- [🗂️ Project Structure](#️-project-structure)
- [⚙️ Compatibility](#️-compatibility)
- [❓ Troubleshooting](#-troubleshooting)
- [👥 Contributors](#-contributors)

---

## 📦 Installation

1. Install **Fabric** (with [Fabric API](https://modrinth.com/mod/fabric-api)) or **NeoForge** for Minecraft **1.21.1**
2. Download the jar for your loader:
   - `pokemon-music-discs-fabric-<version>.jar`
   - `pokemon-music-discs-neoforge-<version>.jar`
3. Put it in your instance's `mods/` folder

> [!IMPORTANT]
> The mod must be installed **on the server and on every client**: items and recipes live on the server, textures and sounds on the client.

> [!NOTE]
> The mod replaces the old datapack/resourcepack: remove them from your worlds and resource packs. Old discs (modified `music_disc_13`) are **not** converted.

### Building from source

```
./gradlew build
```
The jars end up in `fabric/build/libs/` and `neoforge/build/libs/`.

---

## 🎮 Usage

### Using a disc

1. Craft the desired disc (see [Crafting Recipes](#️-crafting-recipes))
2. **Right-click** a **Jukebox** with the disc in hand
3. The music plays 🎶

In creative mode, the discs are in the **Tools & Utilities** tab. You can also get them with:
```
/give @p pokemon_disc:cynthia_battle
```

> [!TIP]
> You can stop the music by **right-clicking the Jukebox** with an empty hand.

---

## 🛠️ Crafting Recipes

> [!NOTE]
> All discs share the same crafting pattern: **8 Paper + 1 unique ingredient** in a crafting table (shapeless recipe — item order doesn't matter).

```
[ Paper ] [ Paper ] [ Paper ]
[ Paper ] [INGREDIENT] [ Paper ]
[ Paper ] [ Paper ] [ Paper ]
```

### Recipe Table

| 🎵 Disc | 🔑 Central Ingredient | 🎨 Theme |
|---|---|---|
| **Elsa Mina Battle** | `minecraft:packed_ice` | ❄️ Electric / Fairy |
| **Red's Theme** | `minecraft:red_dye` | 🔴 Legendary |
| **Timo's Battle** | `minecraft:white_dye` | ⚪ Battle |
| **Volo, The Seeker** | `minecraft:amethyst_shard` | 💜 Arceus / Hisui |
| **Cynthia Theme** | `minecraft:diamond` | 💎 Sinnoh Champion |
| **Corvault Battle** | `minecraft:echo_shard` | 🩵 Dragon |
| **Diantha's Challenge** | `minecraft:purple_dye` | 🌸 Kalos Champion |
| **DJM Dialga Final Theme** | `minecraft:clock` | 🕐 Time Legendary |
| **Final Boss (EV)** | `minecraft:nether_star` | ⭐ Final Boss |
| **Gladion's Battle** | `minecraft:black_dye` | ⚫ Alola Rival |
| **Guzma's Battle** | `minecraft:spider_eye` | 🕷️ Team Skull |
| **Gym Battle (SL)** | `minecraft:blaze_powder` | 🔥 Scarlet/Violet Gym |
| **Gym Battle (EB)** | `minecraft:gold_ingot` | 🟡 Sword/Shield Gym |
| **Iris The Champion** | `minecraft:dragon_breath` | 🐉 Unova Champion |
| **Jasmine's Battle** | `minecraft:pink_dye` | ⚙️ Steel |
| **Penny's Battle** | `minecraft:emerald` | 💚 Team Star |
| **Red & Blue's Theme** | `minecraft:lapis_lazuli` | 🔵 Legendary Rivals |
| **Team Star Battle** | `minecraft:coal` | ⭐ Team Star |
| **Ultra Necrozma** | `minecraft:glowstone_dust` | ✨ Ultra Space |
| **Travis's Battle** | `minecraft:honeycomb` | 🍯 Battle |
| **Zacian Illusion** | `minecraft:prismarine_crystals` | 🧊 Fairy |

---

## 🎵 Music List

<details>
<summary><b>📜 Show all 21 tracks</b></summary>

| # | English Name | French Name | Item ID |
|---|---|---|---|
| 1 | Elsa Mina Battle | Elsa Mina Battle | `pokemon_disc:elsa_mina_battle` |
| 2 | Red's Theme | Thème de Rouge | `pokemon_disc:red_battle` |
| 3 | Timo's Battle | Combat de Timo | `pokemon_disc:timmy_battle` |
| 4 | Volo, The Seeker | Volo, le Chercheur | `pokemon_disc:volo_battle` |
| 5 | Cynthia Theme | Thème de Cynthia | `pokemon_disc:cynthia_battle` |
| 6 | Corvault Battle | Corvault en Bataille | `pokemon_disc:corvault_battle` |
| 7 | Diantha's Challenge | Le Défi de Dianthéa | `pokemon_disc:dianthea_battle` |
| 8 | DJM Dialga Final Theme | DJM Dialga Thème Final | `pokemon_disc:djm_dialga_final_theme` |
| 9 | Final Boss (EV) | Boss Final (EV) | `pokemon_disc:final_boss_ev` |
| 10 | Gladion's Battle | Combat de Gladio | `pokemon_disc:gladio_battle` |
| 11 | Guzma's Battle | Combat de Guzma | `pokemon_disc:guzma_battle` |
| 12 | Gym Battle (SL) | Combat d'Arène (SL) | `pokemon_disc:gym_battle_sl` |
| 13 | Gym Battle (EB) | Combat d'Arène (EB) | `pokemon_disc:gym_battle_eb` |
| 14 | Iris The Champion | Iris, la Championne | `pokemon_disc:iris_battle` |
| 15 | Jasmine's Battle | Combat de Jacinthe | `pokemon_disc:jacinthe_battle` |
| 16 | Penny's Battle | Combat de Penny | `pokemon_disc:penny_battle` |
| 17 | Red & Blue's Theme | Thème Rouge & Bleu | `pokemon_disc:red_blue_battle` |
| 18 | Team Star Battle | Combat Team Star | `pokemon_disc:teamstar_battle` |
| 19 | Ultra Necrozma | Ultra-Necrozma | `pokemon_disc:ultranecrozma_battle` |
| 20 | Travis's Battle | Combat de Travis | `pokemon_disc:travis_battle` |
| 21 | Zacian Illusion | L'Illusion de Zacian | `pokemon_disc:zacian_illusion` |

</details>

---

## 🗂️ Project Structure

```
Pokemon-Music-Discs/
├── common/                     # Code and resources shared by both loaders
│   └── src/main/
│       ├── java/.../PokemonDiscs.java          # Disc list + item properties
│       └── resources/
│           ├── assets/pokemon_disc/
│           │   ├── lang/                       # en_us.json, fr_fr.json
│           │   ├── models/item/                # 21 models
│           │   ├── textures/item/              # 21 textures PNG
│           │   ├── sounds.json
│           │   └── sounds/records/             # 21 .ogg files
│           └── data/pokemon_disc/
│               ├── jukebox_song/               # 21 songs (real track lengths)
│               └── recipe/                     # 21 recipes
├── fabric/                     # Item registration via Fabric API
├── neoforge/                   # Item registration via DeferredRegister
├── gradle/publish.gradle       # Modrinth / CurseForge publishing
└── .github/                    # Workflows build & release
```

---

## ⚙️ Compatibility

| Criterion | Value |
|---|---|
| **Minecraft version** | `1.21.1` |
| **Loader** | Fabric (+ Fabric API) / NeoForge |
| **Java** | 21 |

---

## ❓ Troubleshooting

<details>
<summary><b>🔇 The music doesn't play</b></summary>

1. Make sure the mod is also installed **on the client**
2. Check the **Jukebox/Note Blocks** volume in Options → Music & Sounds
3. Test with `/playsound pokemon_disc:music_disc.corvault_battle record @p`

</details>

<details>
<summary><b>🧩 The recipes don't show up</b></summary>

1. Make sure the mod is installed **on the server**
2. Check the logs: `logs/latest.log` (search for `pokemon_disc`)

</details>

---

## 👥 Contributors

<div align="center">

|                                             Avatar                                              |      Name       |     Role     |
|:-----------------------------------------------------------------------------------------------:|:---------------:|:------------:|
| <img src="https://github.com/matheo-1712.png" width="64" height="64" style="border-radius:50%"> | **matheo-1712** | ⚙️ Developer |

</div>

> [!NOTE]
> Want to contribute? Feel free to open a pull request or suggest new Pokémon music tracks!

---

<div align="center">

🌐 [Version française](README.md) · 📂 [Project Structure](#️-project-structure) · 🔝 [Back to top](#-pokémon-music-discs)

</div>
