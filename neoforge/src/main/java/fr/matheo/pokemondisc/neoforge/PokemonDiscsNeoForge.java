package fr.matheo.pokemondisc.neoforge;

import java.util.ArrayList;
import java.util.List;

import fr.matheo.pokemondisc.PokemonDiscs;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(PokemonDiscs.MODID)
public class PokemonDiscsNeoForge {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PokemonDiscs.MODID);
    private static final List<DeferredItem<Item>> DISCS = new ArrayList<>();

    static {
        for (String name : PokemonDiscs.DISCS) {
            DISCS.add(ITEMS.registerItem(name, Item::new, PokemonDiscs.properties(name)));
        }
    }

    public PokemonDiscsNeoForge(IEventBus modBus) {
        ITEMS.register(modBus);
        modBus.addListener(PokemonDiscsNeoForge::addToCreativeTab);
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            DISCS.forEach(event::accept);
        }
    }
}
