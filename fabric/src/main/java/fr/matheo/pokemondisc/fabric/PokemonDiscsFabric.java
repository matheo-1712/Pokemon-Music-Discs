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

public class PokemonDiscsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        List<Item> discs = new ArrayList<>();
        for (String name : PokemonDiscs.DISCS) {
            discs.add(Registry.register(BuiltInRegistries.ITEM, PokemonDiscs.id(name), new Item(PokemonDiscs.properties(name))));
        }
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> discs.forEach(entries::accept));
    }
}
