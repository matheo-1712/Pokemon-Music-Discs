package fr.matheo.pokemondisc.client;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.google.gson.JsonElement;
import fr.matheo.pokemondisc.PokemonDiscs;
import fr.matheo.pokemondisc.mixin.LevelRendererAccessor;
import fr.matheo.pokemondisc.mixin.SoundEngineAccessor;
import fr.matheo.pokemondisc.mixin.SoundManagerAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.RandomSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Joue les musiques de biome à la place du MusicManager vanilla. Celles d'un biome sont lues dans
 * {@code assets/pokemon_disc/biomes/<namespace>/<biome>.json}, généré depuis biomes/ (voir
 * gradle/discs.gradle) : {@code {"musics": ["pokemon_disc:music.route_1", ...]}}.
 * <p>
 * La musique vanilla reprend la main quand le biome n'a pas de musique, quand le curseur « Musiques
 * de biome » est à 0, face à l'Ender Dragon et sur les écrans qui ont leur propre musique.
 */
public final class BiomeMusicPlayer {
    private static final Logger LOGGER = LoggerFactory.getLogger(PokemonDiscs.MODID);
    /** Pause entre deux morceaux, en ticks (1 s). */
    private static final int DELAY = 20;
    /** Portée d'un jukebox, en blocs (volume 4 x 16, voir {@code SimpleSoundInstance.forJukeboxSong}). */
    private static final double JUKEBOX_RANGE = 64.0;
    private static final RandomSource RANDOM = RandomSource.create();

    private static BiomeMusicSound current;
    private static ResourceLocation biome;
    private static List<ResourceLocation> musics = List.of();
    /** Morceaux en train de s'éteindre : ils reprennent où ils en étaient si on revient dans leur biome. */
    private static final List<BiomeMusicSound> fadingOut = new ArrayList<>();
    private static ResourceLocation lastPlayed;
    /** Dernière musique annoncée : une piste qui repasse en boucle dans son biome ne l'est qu'une fois. */
    private static ResourceLocation announced;
    private static int delay;

    private BiomeMusicPlayer() {
    }

    /** @return true si le mod gère la musique, false pour laisser faire Minecraft. */
    public static boolean tick(Minecraft mc) {
        if (mc.level == null || mc.player == null) {
            current = null;
            biome = null;
            musics = List.of();
            fadingOut.clear();
            announced = null;
            delay = 0;
            return false;
        }
        SoundManager sounds = mc.getSoundManager();
        fadingOut.removeIf(sound -> !isPlaying(sounds, sound));
        if (current != null && !isPlaying(sounds, current)) {
            current = null; // fin du morceau : pause avant le suivant
            delay = DELAY;
        }

        BlockPos pos = mc.player.blockPosition();
        // Juste après un /tp le chunk n'est pas encore là et son biome serait faux.
        if (mc.level.hasChunkAt(pos)) {
            ResourceLocation here = mc.level.getBiome(pos).unwrapKey().map(ResourceKey::location).orElse(null);
            if (!Objects.equals(here, biome)) {
                biome = here;
                musics = here == null ? List.of() : load(mc, here);
                // On garde le morceau en cours s'il fait aussi partie des musiques du nouveau biome.
                if (current != null && !musics.contains(current.getLocation())) {
                    fadeOutCurrent();
                }
                if (current == null) {
                    announced = null;
                }
                delay = 0; // nouveau biome : la musique démarre tout de suite
            }
        }

        float jukeboxes = jukeboxAttenuation(mc, sounds);
        if (current != null) {
            current.setAttenuation(jukeboxes);
        }
        fadingOut.forEach(sound -> sound.setAttenuation(jukeboxes));

        if (musics.isEmpty() || vanillaHasPriority(mc)) {
            fadeOutCurrent();
            delay = 0;
            return !fadingOut.isEmpty(); // Minecraft reprend la main une fois le fondu terminé
        }
        if (current == null && delay-- <= 0) {
            play(mc, sounds, jukeboxes);
        }
        return true;
    }

    /**
     * {@code SoundManager.isActive} répond toujours true pour un son que Minecraft a coupé parce que le
     * curseur de sa catégorie est à 0 (un disque par exemple) : on regarde s'il a encore un canal audio.
     */
    private static boolean isPlaying(SoundManager sounds, SoundInstance sound) {
        SoundEngineAccessor engine = (SoundEngineAccessor) ((SoundManagerAccessor) sounds).pokemonDisc$getSoundEngine();
        return engine.pokemonDisc$getInstanceToChannel().containsKey(sound);
    }

    private static boolean vanillaHasPriority(Minecraft mc) {
        return BiomeMusicVolume.get() <= 0.0F
                || mc.gui.getBossOverlay().shouldPlayMusic()
                || mc.screen != null && mc.screen.getBackgroundMusic() != null;
    }

    private static void fadeOutCurrent() {
        if (current != null) {
            current.fadeOut();
            fadingOut.add(current);
            current = null;
            announced = null;
        }
    }

    /** De 0 contre un jukebox qui joue à 1 hors de sa portée : le disque prend le dessus en s'approchant. */
    private static float jukeboxAttenuation(Minecraft mc, SoundManager sounds) {
        double nearest = JUKEBOX_RANGE;
        Map<BlockPos, SoundInstance> songs = ((LevelRendererAccessor) mc.levelRenderer).pokemonDisc$getPlayingJukeboxSongs();
        for (Map.Entry<BlockPos, SoundInstance> song : songs.entrySet()) {
            if (isPlaying(sounds, song.getValue())) {
                nearest = Math.min(nearest, Math.sqrt(song.getKey().distToCenterSqr(mc.player.position())));
            }
        }
        return (float) (nearest / JUKEBOX_RANGE);
    }

    private static List<ResourceLocation> load(Minecraft mc, ResourceLocation biome) {
        ResourceLocation file = PokemonDiscs.id("biomes/" + biome.getNamespace() + "/" + biome.getPath() + ".json");
        Resource resource = mc.getResourceManager().getResource(file).orElse(null);
        if (resource == null) {
            return List.of();
        }
        try (Reader reader = resource.openAsReader()) {
            return GsonHelper.getAsJsonArray(GsonHelper.parse(reader), "musics").asList().stream()
                    .map(JsonElement::getAsString)
                    .map(ResourceLocation::parse)
                    .filter(music -> mc.getSoundManager().getSoundEvent(music) != null)
                    .toList();
        } catch (Exception e) {
            LOGGER.error("Fichier de musiques invalide : {}", file, e);
            return List.of();
        }
    }

    private static void play(Minecraft mc, SoundManager sounds, float attenuation) {
        for (BiomeMusicSound old : fadingOut) {
            if (musics.contains(old.getLocation()) && !old.isStopped()) {
                fadingOut.remove(old);
                old.fadeIn();
                current = old;
                announced = old.getLocation();
                return;
            }
        }
        // Tirage au hasard, en évitant de rejouer deux fois de suite le même morceau.
        List<ResourceLocation> choices = musics.stream().filter(music -> !music.equals(lastPlayed)).toList();
        if (choices.isEmpty()) {
            choices = musics;
        }
        ResourceLocation music = choices.get(RANDOM.nextInt(choices.size()));
        BiomeMusicSound sound = new BiomeMusicSound(SoundEvent.createVariableRangeEvent(music), attenuation);
        sounds.play(sound);
        if (!isPlaying(sounds, sound)) {
            delay = DELAY; // refusé (volume général à 0, combat Cobblemon...) : on réessaie bientôt
            return;
        }
        current = sound;
        lastPlayed = music;
        if (!music.equals(announced)) {
            announced = music;
            BiomeMusicToast.show(mc, music);
        }
        LOGGER.debug("Musique de biome : {} ({})", music, biome);
    }
}
