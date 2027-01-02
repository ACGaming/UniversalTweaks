package mod.acgaming.universaltweaks.bugfixes.entities.minecart.sound.mixin;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.SoundManager;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(SoundManager.class)
public abstract class UTSilentStartMixin
{
    // Sounds with a volume of zero are skipped, but minecart sounds need to keep running to become audible once the minecart moves
    // The clamped volume is never negative, so the check always fails for them
    @ModifyConstant(method = "playSound", constant = @Constant(floatValue = 0.0F),
        slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/audio/SoundManager;getClampedVolume(Lnet/minecraft/client/audio/ISound;)F")))
    private float utCanStartSilent(float skippedVolume, ISound sound)
    {
        return sound instanceof MovingSoundMinecart || sound instanceof MovingSoundMinecartRiding ? -1.0F : skippedVolume;
    }
}
