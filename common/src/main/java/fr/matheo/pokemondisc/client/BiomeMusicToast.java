package fr.matheo.pokemondisc.client;

import java.util.Arrays;
import java.util.stream.Collectors;

import fr.matheo.pokemondisc.PokemonDiscs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Notification avec le nom de la musique de biome qui démarre. */
public class BiomeMusicToast implements Toast {
    private static final ResourceLocation BACKGROUND = ResourceLocation.withDefaultNamespace("toast/advancement");
    private static final Component HEADER = Component.translatable("biome_music.pokemon_disc.toast");
    private static final double DISPLAY_TIME = 5000.0;
    private static final int MIN_WIDTH = 160;
    private static final int MAX_WIDTH = 240;
    private static final int TEXT_X = 30;
    private static final int MARGIN = 8;

    private String title;
    private ItemStack icon;
    private int width;
    private long lastChanged;
    private boolean changed;

    private BiomeMusicToast(ResourceLocation music) {
        set(music);
    }

    /** Une seule notification à la fois : celle déjà affichée passe à la nouvelle musique. */
    public static void show(Minecraft mc, ResourceLocation music) {
        BiomeMusicToast toast = mc.getToasts().getToast(BiomeMusicToast.class, NO_TOKEN);
        if (toast == null) {
            mc.getToasts().addToast(new BiomeMusicToast(music));
        } else {
            toast.set(music);
        }
    }

    private void set(ResourceLocation music) {
        Font font = Minecraft.getInstance().font;
        // Titre généré par gradle/discs.gradle ; à défaut (son d'un autre mod), le nom du son mis en forme.
        String full = Component.translatableWithFallback(music.toLanguageKey("biome_music"), readableName(music)).getString();
        int maxText = MAX_WIDTH - TEXT_X - MARGIN;
        title = font.width(full) <= maxText
                ? full
                : font.plainSubstrByWidth(full, maxText - font.width(CommonComponents.ELLIPSIS)) + CommonComponents.ELLIPSIS.getString();
        width = Math.max(MIN_WIDTH, TEXT_X + Math.max(font.width(title), font.width(HEADER)) + MARGIN);
        // L'item du disque quand la musique en est un.
        icon = new ItemStack(music.getNamespace().equals(PokemonDiscs.MODID)
                ? BuiltInRegistries.ITEM.getOptional(PokemonDiscs.id(lastPart(music))).orElse(Items.JUKEBOX)
                : Items.JUKEBOX);
        changed = true;
    }

    private static String lastPart(ResourceLocation music) {
        return music.getPath().substring(music.getPath().lastIndexOf('.') + 1);
    }

    private static String readableName(ResourceLocation music) {
        return Arrays.stream(lastPart(music).split("[_/]+"))
                .filter(word -> !word.isEmpty())
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public Visibility render(GuiGraphics graphics, ToastComponent toasts, long time) {
        if (changed) {
            lastChanged = time;
            changed = false;
        }
        // Le fond vanilla fait 160 pixels : au-delà, on répète son milieu entre ses deux bords.
        int edge = MIN_WIDTH / 2;
        graphics.blitSprite(BACKGROUND, MIN_WIDTH, height(), 0, 0, 0, 0, edge, height());
        for (int x = edge; x < width - edge; x += edge) {
            graphics.blitSprite(BACKGROUND, MIN_WIDTH, height(), edge / 2, 0, x, 0, Math.min(edge, width - edge - x), height());
        }
        graphics.blitSprite(BACKGROUND, MIN_WIDTH, height(), edge, 0, width - edge, 0, edge, height());

        Font font = toasts.getMinecraft().font;
        graphics.renderFakeItem(icon, 8, 8);
        graphics.drawString(font, HEADER, TEXT_X, 7, 0xFFFFFF00, false);
        graphics.drawString(font, title, TEXT_X, 18, 0xFFFFFFFF, false);
        return time - lastChanged < DISPLAY_TIME * toasts.getNotificationDisplayTimeMultiplier() ? Visibility.SHOW : Visibility.HIDE;
    }
}
