package fr.matheo.pokemondisc.client;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonObject;
import fr.matheo.pokemondisc.PokemonDiscs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Le curseur « Musiques de biome » d'Options > Musique et sons. SoundSource est un enum fermé : la
 * valeur est donc gardée dans config/pokemon_disc.json, écrit en même temps que options.txt.
 */
public final class BiomeMusicVolume {
    private static final Logger LOGGER = LoggerFactory.getLogger(PokemonDiscs.MODID);
    private static final String KEY = "biome_music_volume";
    private static final String CAPTION = "options.pokemon_disc.biome_music";

    private static double saved = load();

    public static final OptionInstance<Double> OPTION = new OptionInstance<>(
            CAPTION,
            OptionInstance.cachedConstantTooltip(Component.translatable(CAPTION + ".tooltip")),
            BiomeMusicVolume::label,
            OptionInstance.UnitDouble.INSTANCE,
            saved,
            value -> { });

    private BiomeMusicVolume() {
    }

    public static float get() {
        return OPTION.get().floatValue();
    }

    /** Même affichage que les curseurs vanilla. */
    private static Component label(Component caption, double value) {
        return value == 0.0
                ? Options.genericValueLabel(caption, CommonComponents.OPTION_OFF)
                : Component.translatable("options.percent_value", caption, (int) (value * 100.0));
    }

    private static Path file() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve(PokemonDiscs.MODID + ".json");
    }

    private static double load() {
        Path file = file();
        if (Files.exists(file)) {
            try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                return Mth.clamp(GsonHelper.getAsDouble(GsonHelper.parse(reader), KEY, 1.0), 0.0, 1.0);
            } catch (Exception e) {
                LOGGER.error("Réglages illisibles : {}", file, e);
            }
        }
        return 1.0;
    }

    public static void save() {
        double value = OPTION.get();
        if (value == saved) {
            return;
        }
        Path file = file();
        JsonObject json = new JsonObject();
        json.addProperty(KEY, value);
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, json + "\n", StandardCharsets.UTF_8);
            saved = value;
        } catch (Exception e) {
            LOGGER.error("Impossible d'enregistrer {}", file, e);
        }
    }
}
