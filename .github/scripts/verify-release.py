"""Validate the Fabric and NeoForge release jars before publishing them anywhere."""

import json
import re
import sys
from zipfile import ZipFile

MOD_ID = "pokemon_disc"


def check_common(jar, names):
    if len(names) != len(set(names)):
        raise ValueError(f"Duplicate entries in {jar.filename}")

    jar.getinfo(f"assets/{MOD_ID}/lang/en_us.json")
    jar.getinfo(f"assets/{MOD_ID}/lang/fr_fr.json")
    sounds = json.loads(jar.read(f"assets/{MOD_ID}/sounds.json"))

    # Every disc needs its whole chain: recipe -> item -> model -> texture, and song -> sound -> ogg.
    discs = sorted(n[len(f"data/{MOD_ID}/recipe/"):-5] for n in names
                   if n.startswith(f"data/{MOD_ID}/recipe/") and n.endswith(".json"))
    if not discs:
        raise ValueError(f"No disc recipes in {jar.filename}")
    for disc in discs:
        model = json.loads(jar.read(f"assets/{MOD_ID}/models/item/{disc}.json"))
        # The disc's own texture, or its game's default one, or the global default one.
        for texture in model["textures"].values():
            namespace, path = texture.split(":", 1)
            jar.getinfo(f"assets/{namespace}/textures/{path}.png")
        ogg = jar.read(f"assets/{MOD_ID}/sounds/records/{disc}.ogg")
        header = ogg.find(b"\x01vorbis")
        # A stereo track is heard at full volume everywhere: only mono sounds fade with distance.
        if header < 0 or ogg[header + 11] != 1:
            raise ValueError(f"{disc}.ogg is not mono")
        song = json.loads(jar.read(f"data/{MOD_ID}/jukebox_song/{disc}.json"))
        sound = song["sound_event"].split(":", 1)[1]
        if sound not in sounds:
            raise ValueError(f"{disc}: sound {sound} missing from sounds.json")
    tagged = json.loads(jar.read("data/c/tags/item/music_discs.json"))["values"]
    if sorted(tagged) != [f"{MOD_ID}:{d}" for d in discs]:
        raise ValueError("c:music_discs does not list exactly the mod's discs")

    # Biome music: biome -> sound -> ogg, and the title shown when it starts.
    english = json.loads(jar.read(f"assets/{MOD_ID}/lang/en_us.json"))
    for name in names:
        if name.startswith(f"assets/{MOD_ID}/biomes/") and name.endswith(".json"):
            for music in json.loads(jar.read(name))["musics"]:
                sound = music.split(":", 1)[1]
                if not music.startswith(f"{MOD_ID}:"):
                    continue  # a sound from Minecraft or another mod
                if sound not in sounds:
                    raise ValueError(f"{name}: sound {sound} missing from sounds.json")
                if f"biome_music.{MOD_ID}.{sound}" not in english:
                    raise ValueError(f"{name}: {sound} has no title")
                for entry in sounds[sound]["sounds"]:
                    namespace, path = entry["name"].split(":", 1)
                    jar.getinfo(f"assets/{namespace}/sounds/{path}.ogg")

    mixins = json.loads(jar.read(f"{MOD_ID}.mixins.json"))
    for mixin in mixins["client"]:
        jar.getinfo(f"{mixins['package'].replace('.', '/')}/{mixin}.class")
    return discs


def verify_fabric(path, version):
    with ZipFile(path) as jar:
        names = jar.namelist()
        discs = check_common(jar, names)
        metadata = json.loads(jar.read("fabric.mod.json"))
        if metadata["id"] != MOD_ID or metadata["version"] != version:
            raise ValueError("Fabric jar ID/version does not match the requested release")
        for entry in metadata["entrypoints"]["main"]:
            name = entry["value"] if isinstance(entry, dict) else entry
            jar.getinfo(name.replace(".", "/") + ".class")
        if f"{MOD_ID}.mixins.json" not in metadata["mixins"]:
            raise ValueError("Mixins not declared in fabric.mod.json")
        # Without it, the mixins cannot find Minecraft's production names and the game crashes.
        jar.getinfo(json.loads(jar.read(f"{MOD_ID}.mixins.json"))["refmap"])
        if any(n.startswith("fr/matheo/pokemondisc/neoforge/") for n in names):
            raise ValueError("NeoForge classes bundled in the Fabric jar")
    print(f"Verified Fabric {version} ({len(discs)} discs): {path}")


def verify_neoforge(path, version):
    with ZipFile(path) as jar:
        names = jar.namelist()
        discs = check_common(jar, names)
        toml = jar.read("META-INF/neoforge.mods.toml").decode("utf-8")
        if not re.search(rf'^modId = "{MOD_ID}"$', toml, re.M) or \
                not re.search(rf'^version = "{re.escape(version)}"$', toml, re.M):
            raise ValueError("NeoForge jar ID/version does not match the requested release")
        if f'config = "{MOD_ID}.mixins.json"' not in toml:
            raise ValueError("Mixins not declared in neoforge.mods.toml")
        jar.getinfo("fr/matheo/pokemondisc/neoforge/PokemonDiscsNeoForge.class")
        if any(n.startswith("fr/matheo/pokemondisc/fabric/") for n in names):
            raise ValueError("Fabric classes bundled in the NeoForge jar")
    print(f"Verified NeoForge {version} ({len(discs)} discs): {path}")


if __name__ == "__main__":
    if len(sys.argv) != 4:
        raise SystemExit("Usage: verify-release.py FABRIC_JAR NEOFORGE_JAR VERSION")
    verify_fabric(sys.argv[1], sys.argv[3])
    verify_neoforge(sys.argv[2], sys.argv[3])
