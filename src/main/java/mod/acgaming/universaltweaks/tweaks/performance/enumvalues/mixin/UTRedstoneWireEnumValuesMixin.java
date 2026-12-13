package mod.acgaming.universaltweaks.tweaks.performance.enumvalues.mixin;

import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.util.EnumFacing;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Courtesy of JellySquid (Lithium, alloc.enum_values)
@Mixin(BlockRedstoneWire.class)
public abstract class UTRedstoneWireEnumValuesMixin
{
    @Redirect(method = {"calculateCurrentChanges", "notifyWireNeighborsOfStateChange"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/EnumFacing;values()[Lnet/minecraft/util/EnumFacing;"))
    private EnumFacing[] utCachedFacings()
    {
        return EnumFacing.VALUES;
    }
}
