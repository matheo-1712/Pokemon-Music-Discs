package fr.matheo.pokemondisc;

import java.util.List;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;

/**
 * Les disques, construits comme les disques vanilla (voir Items, SoundEvents et JukeboxSongs) :
 * <ul>
 *     <li>item {@code pokemon_disc:<nom>} nommé « Disque de musique » ;</li>
 *     <li>son enregistré {@code pokemon_disc:music_disc.<nom>} (sounds.json, en streaming) ;</li>
 *     <li>chanson {@code pokemon_disc:<nom>} (data/pokemon_disc/jukebox_song/&lt;nom&gt;.json),
 *         décrite par la clé de traduction {@code jukebox_song.pokemon_disc.<nom>}.</li>
 * </ul>
 * Ressources et liste sont générées au build depuis discs/&lt;jeu&gt;/&lt;disque&gt;/ ; les deux loaders n'ont
 * plus qu'à enregistrer les sons puis les items à partir de cette liste.
 */
public final class PokemonDiscs {
    public static final String MODID = "pokemon_disc";

    /** Rangés par jeu puis par nom ; générés depuis discs/<jeu>/<disque>/ (voir gradle/discs.gradle). */
    public static final List<String> DISCS = DiscList.DISCS;

    private PokemonDiscs() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    /** Même nommage que vanilla ({@code minecraft:music_disc.13}). */
    public static ResourceLocation soundId(String disc) {
        return id("music_disc." + disc);
    }

    /** Portée variable, comme {@code SoundEvents.registerForHolder} pour les disques vanilla. */
    public static SoundEvent createSound(String disc) {
        return SoundEvent.createVariableRangeEvent(soundId(disc));
    }

    public static ResourceKey<JukeboxSong> song(String disc) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, id(disc));
    }

    /** Copie exacte des propriétés de {@code Items.MUSIC_DISC_13}. */
    public static Item.Properties properties(String disc) {
        return new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(song(disc));
    }
}
