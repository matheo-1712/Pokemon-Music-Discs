package fr.matheo.pokemondisc.client;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;

/**
 * Musique de biome : volume = fondu x atténuation des jukebox x curseur « Musiques de biome ».
 * <p>
 * Elle reste dans la catégorie MUSIC pour que les autres mods la reconnaissent (Cobblemon met cette
 * catégorie en pause pendant ses combats), mais SoundEngineMixin l'affranchit du curseur « Musique ».
 */
public class BiomeMusicSound extends AbstractTickableSoundInstance {
    /** Durée d'un fondu complet, en ticks (0,5 s). */
    private static final float STEP = 1.0F / 10.0F;

    private float fade = 0.0F;
    private float targetFade = 1.0F;
    private float attenuationFactor;
    private float targetAttenuation;

    public BiomeMusicSound(SoundEvent event, float attenuationFactor) {
        super(event, SoundSource.MUSIC, SoundInstance.createUnseededRandom());
        this.looping = false;
        this.delay = 0;
        this.relative = true;
        this.attenuation = Attenuation.NONE;
        this.volume = 0.0F;
        this.attenuationFactor = attenuationFactor;
        this.targetAttenuation = attenuationFactor;
    }

    public void fadeIn() {
        targetFade = 1.0F;
    }

    public void fadeOut() {
        targetFade = 0.0F;
    }

    public void setAttenuation(float target) {
        targetAttenuation = target;
    }

    @Override
    public boolean canStartSilent() {
        return true; // sinon le moteur refuse de lancer un son à volume 0
    }

    @Override
    public void tick() {
        fade = Mth.approach(fade, targetFade, STEP);
        attenuationFactor = Mth.approach(attenuationFactor, targetAttenuation, STEP);
        volume = fade * attenuationFactor * BiomeMusicVolume.get();
        if (targetFade == 0.0F && fade == 0.0F) {
            stop();
        }
    }
}
