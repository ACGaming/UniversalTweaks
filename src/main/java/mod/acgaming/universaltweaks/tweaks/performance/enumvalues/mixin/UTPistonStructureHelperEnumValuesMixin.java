package mod.acgaming.universaltweaks.tweaks.performance.enumvalues.mixin;

import net.minecraft.block.state.BlockPistonStructureHelper;
import net.minecraft.util.EnumFacing;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Courtesy of JellySquid (Lithium, alloc.enum_values)
@Mixin(BlockPistonStructureHelper.class)
public abstract class UTPistonStructureHelperEnumValuesMixin
{
    @Redirect(method = {"addBranchingBlocks"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/EnumFacing;values()[Lnet/minecraft/util/EnumFacing;"))
    private EnumFacing[] utCachedFacings()
    {
        return EnumFacing.VALUES;
    }
}
