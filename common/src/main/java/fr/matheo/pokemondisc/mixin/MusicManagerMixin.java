package fr.matheo.pokemondisc.mixin;

import fr.matheo.pokemondisc.client.BiomeMusicPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Tant que BiomeMusicPlayer gère la musique, celle de Minecraft se tait. */
@Mixin(MusicManager.class)
public abstract class MusicManagerMixin {
    @Shadow
    private SoundInstance currentMusic;

    @Shadow
    public abstract void stopPlaying();

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void pokemonDisc$tick(CallbackInfo ci) {
        if (BiomeMusicPlayer.tick(Minecraft.getInstance())) {
            if (currentMusic != null) {
                stopPlaying(); // ex. musique du menu encore en cours à l'arrivée dans le monde
            }
            ci.cancel();
        }
    }
}
