package fr.matheo.pokemondisc.neoforge;

import java.util.ArrayList;
import java.util.List;

import fr.matheo.pokemondisc.PokemonDiscs;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(PokemonDiscs.MODID)
public class PokemonDiscsNeoForge {
    private static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, PokemonDiscs.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PokemonDiscs.MODID);
    private static final List<DeferredItem<Item>> DISCS = new ArrayList<>();

    static {
        for (String disc : PokemonDiscs.DISCS) {
            SOUNDS.register(PokemonDiscs.soundId(disc).getPath(), () -> PokemonDiscs.createSound(disc));
            DISCS.add(ITEMS.registerItem(disc, Item::new, PokemonDiscs.properties(disc)));
        }
    }

    public PokemonDiscsNeoForge(IEventBus modBus) {
        SOUNDS.register(modBus);
        ITEMS.register(modBus);
        modBus.addListener(PokemonDiscsNeoForge::addToCreativeTab);
    }

    /** Juste après le dernier disque vanilla de l'onglet, dans l'ordre de la liste. */
    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.TOOLS_AND_UTILITIES) {
            return;
        }
        ItemStack previous = new ItemStack(Items.MUSIC_DISC_PIGSTEP);
        for (DeferredItem<Item> disc : DISCS) {
            ItemStack stack = new ItemStack(disc.get());
            event.insertAfter(previous, stack, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            previous = stack;
        }
    }
}
