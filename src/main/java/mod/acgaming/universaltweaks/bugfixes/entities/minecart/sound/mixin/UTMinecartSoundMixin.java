package mod.acgaming.universaltweaks.bugfixes.entities.minecart.sound.mixin;

import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// MC-37557
// https://bugs.mojang.com/browse/MC-37557
@Mixin(MovingSoundMinecart.class)
public abstract class UTMinecartSoundMixin extends MovingSound
{
    protected UTMinecartSoundMixin(SoundEvent soundIn, SoundCategory categoryIn)
    {
        super(soundIn, categoryIn);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void utStartSilentAtMinecart(EntityMinecart minecartIn, CallbackInfo ci)
    {
        this.volume = 0.0F;
        this.xPosF = (float) minecartIn.posX;
        this.yPosF = (float) minecartIn.posY;
        this.zPosF = (float) minecartIn.posZ;
    }
}
