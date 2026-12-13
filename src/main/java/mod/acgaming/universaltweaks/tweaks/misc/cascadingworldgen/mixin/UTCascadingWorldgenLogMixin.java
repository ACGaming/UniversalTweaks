package mod.acgaming.universaltweaks.tweaks.misc.cascadingworldgen.mixin;

import net.minecraft.world.chunk.Chunk;

import mod.acgaming.universaltweaks.UniversalTweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Chunk.class)
public abstract class UTCascadingWorldgenLogMixin
{
    @Inject(method = "logCascadingWorldGeneration", at = @At("TAIL"), remap = false)
    private void utLogStackTrace(CallbackInfo ci)
    {
        UniversalTweaks.LOGGER.warn("Cascading worldgen stack trace", new Throwable());
    }
}
