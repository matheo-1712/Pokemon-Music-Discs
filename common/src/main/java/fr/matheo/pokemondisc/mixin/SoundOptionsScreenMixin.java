package fr.matheo.pokemondisc.mixin;

import java.util.Arrays;

import fr.matheo.pokemondisc.client.BiomeMusicVolume;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.options.SoundOptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Ajoute le curseur « Musiques de biome » à la suite de ceux de Minecraft. */
@Mixin(SoundOptionsScreen.class)
public abstract class SoundOptionsScreenMixin {
    @Inject(method = "getAllSoundOptionsExceptMaster", at = @At("RETURN"), cancellable = true)
    private void pokemonDisc$addBiomeMusic(CallbackInfoReturnable<OptionInstance<?>[]> cir) {
        OptionInstance<?>[] vanilla = cir.getReturnValue();
        OptionInstance<?>[] options = Arrays.copyOf(vanilla, vanilla.length + 1);
        options[vanilla.length] = BiomeMusicVolume.OPTION;
        cir.setReturnValue(options);
    }
}
