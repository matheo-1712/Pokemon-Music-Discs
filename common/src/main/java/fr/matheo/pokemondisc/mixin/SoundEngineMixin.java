package fr.matheo.pokemondisc.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fr.matheo.pokemondisc.client.BiomeMusicSound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Les musiques de biome ont leur propre curseur : elles ignorent celui de la catégorie « Musique ». */
@Mixin(SoundEngine.class)
public abstract class SoundEngineMixin {
    @Inject(method = "calculateVolume(Lnet/minecraft/client/resources/sounds/SoundInstance;)F", at = @At("HEAD"), cancellable = true)
    private void pokemonDisc$calculateVolume(SoundInstance sound, CallbackInfoReturnable<Float> cir) {
        if (sound instanceof BiomeMusicSound) {
            // Jamais tout à fait 0 : bouger un curseur arrête pour de bon les sons à volume nul,
            // alors que la musique peut n'être muette que le temps d'un disque.
            cir.setReturnValue(Math.clamp(sound.getVolume(), 1.0E-4F, 1.0F));
        }
    }

    /** À chaque tick, Minecraft coupe les sons dont le curseur de catégorie est à 0. */
    @ModifyExpressionValue(method = "tickNonPaused", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;getSoundSourceVolume(Lnet/minecraft/sounds/SoundSource;)F"))
    private float pokemonDisc$keepBiomeMusic(float volume, @Local SoundInstance sound) {
        return sound instanceof BiomeMusicSound ? 1.0F : volume;
    }
}
