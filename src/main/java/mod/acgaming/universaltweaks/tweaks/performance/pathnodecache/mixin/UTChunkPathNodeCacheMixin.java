package mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.mixin;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodeCacheHolder;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Chunk.class)
public abstract class UTChunkPathNodeCacheMixin
{
    @Shadow
    @Final
    private World world;

    @Shadow
    @Final
    public int x;

    @Shadow
    @Final
    public int z;

    @Inject(method = "setBlockState", at = @At("RETURN"))
    private void utInvalidateOnSet(BlockPos pos, IBlockState state, CallbackInfoReturnable<IBlockState> cir)
    {
        if (cir.getReturnValue() != null && this.world != null) ((UTPathNodeCacheHolder) this.world).ut$getPathNodeCache().invalidateAround(pos.getX(), pos.getY(), pos.getZ());
    }

    @Inject(method = {"onLoad", "onUnload"}, at = @At("HEAD"))
    private void utInvalidateOnLoadChange(CallbackInfo ci)
    {
        if (this.world != null) ((UTPathNodeCacheHolder) this.world).ut$getPathNodeCache().invalidateChunkAndNeighbors(this.x, this.z);
    }
}
