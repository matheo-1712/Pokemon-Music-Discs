package fr.matheo.pokemondisc.fabric;

import java.util.ArrayList;
import java.util.List;

import fr.matheo.pokemondisc.PokemonDiscs;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public class PokemonDiscsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        List<Item> discs = new ArrayList<>();
        for (String disc : PokemonDiscs.DISCS) {
            Registry.register(BuiltInRegistries.SOUND_EVENT, PokemonDiscs.soundId(disc), PokemonDiscs.createSound(disc));
            discs.add(Registry.register(BuiltInRegistries.ITEM, PokemonDiscs.id(disc), new Item(PokemonDiscs.properties(disc))));
        }

        // Juste après le dernier disque vanilla de l'onglet.
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> entries.addAfter(Items.MUSIC_DISC_PIGSTEP, discs.toArray(ItemLike[]::new)));
    }
}
