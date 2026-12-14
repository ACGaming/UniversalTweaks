package mod.acgaming.universaltweaks.bugfixes.entities.minecart.sound.mixin;

import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// MC-68687
// https://bugs.mojang.com/browse/MC-68687
@Mixin(MovingSoundMinecartRiding.class)
public abstract class UTMinecartRidingSoundMixin extends MovingSound
{
    protected UTMinecartRidingSoundMixin(SoundEvent soundIn, SoundCategory categoryIn)
    {
        super(soundIn, categoryIn);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void utStartSilent(EntityPlayer playerRiding, EntityMinecart minecart, CallbackInfo ci)
    {
        this.volume = 0.0F;
    }
}
