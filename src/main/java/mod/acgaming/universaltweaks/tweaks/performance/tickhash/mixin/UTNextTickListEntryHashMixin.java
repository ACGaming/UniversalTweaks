package mod.acgaming.universaltweaks.tweaks.performance.tickhash.mixin;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.NextTickListEntry;

import it.unimi.dsi.fastutil.HashCommon;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Vec3i#hashCode gives the same value for many nearby positions, which degrades hash sets of scheduled ticks
@Mixin(NextTickListEntry.class)
public abstract class UTNextTickListEntryHashMixin
{
    @Shadow
    @Final
    public BlockPos position;

    @Inject(method = "hashCode", at = @At("HEAD"), cancellable = true, remap = false)
    private void utSpreadHash(CallbackInfoReturnable<Integer> cir)
    {
        cir.setReturnValue((int) HashCommon.mix(this.position.toLong()));
    }
}
