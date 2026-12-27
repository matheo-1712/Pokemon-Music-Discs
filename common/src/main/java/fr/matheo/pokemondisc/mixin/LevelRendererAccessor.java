package fr.matheo.pokemondisc.mixin;

import java.util.Map;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Les jukebox qui jouent, pour baisser la musique de biome à leur approche. */
@Mixin(LevelRenderer.class)
public interface LevelRendererAccessor {
    @Accessor("playingJukeboxSongs")
    Map<BlockPos, SoundInstance> pokemonDisc$getPlayingJukeboxSongs();
}
