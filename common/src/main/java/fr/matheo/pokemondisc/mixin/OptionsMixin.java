package fr.matheo.pokemondisc.mixin;

import fr.matheo.pokemondisc.client.BiomeMusicVolume;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Enregistre le curseur « Musiques de biome » en même temps que les autres options. */
@Mixin(Options.class)
public abstract class OptionsMixin {
    @Inject(method = "save", at = @At("TAIL"))
    private void pokemonDisc$save(CallbackInfo ci) {
        BiomeMusicVolume.save();
    }
}
