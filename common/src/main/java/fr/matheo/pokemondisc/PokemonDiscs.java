package fr.matheo.pokemondisc;

import java.util.List;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

/**
 * Liste des disques, commune aux deux loaders.
 * Chaque nom donne l'item {@code pokemon_disc:<nom>} et joue le jukebox_song du même nom
 * (data/pokemon_disc/jukebox_song/<nom>.json).
 */
public final class PokemonDiscs {
    public static final String MODID = "pokemon_disc";

    public static final List<String> DISCS = List.of(
            "corvault_battle",
            "cynthia_battle",
            "dianthea_battle",
            "djm_dialga_final_theme",
            "elsa_mina_battle",
            "final_boss_ev",
            "gladio_battle",
            "guzma_battle",
            "gym_battle_eb",
            "gym_battle_sl",
            "iris_battle",
            "jacinthe_battle",
            "penny_battle",
            "red_battle",
            "red_blue_battle",
            "teamstar_battle",
            "timmy_battle",
            "travis_battle",
            "ultranecrozma_battle",
            "volo_battle",
            "zacian_illusion"
    );

    private PokemonDiscs() {
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }

    /** Mêmes propriétés que les disques vanilla. */
    public static Item.Properties properties(String name) {
        return new Item.Properties()
                .stacksTo(1)
                .rarity(Rarity.RARE)
                .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, id(name)));
    }
}
