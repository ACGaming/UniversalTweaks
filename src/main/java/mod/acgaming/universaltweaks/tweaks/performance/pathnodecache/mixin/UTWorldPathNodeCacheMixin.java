package mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.mixin;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodeCache;
import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodeCacheHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(World.class)
public abstract class UTWorldPathNodeCacheMixin implements UTPathNodeCacheHolder
{
    @Unique
    private final UTPathNodeCache ut$pathNodeCache = new UTPathNodeCache();

    @Override
    public UTPathNodeCache ut$getPathNodeCache()
    {
        return this.ut$pathNodeCache;
    }

    // Also catches Fluidlogged API fluid changes, which do not go through Chunk#setBlockState
    @Inject(method = "markAndNotifyBlock", at = @At("HEAD"), remap = false)
    private void utInvalidateOnNotify(BlockPos pos, Chunk chunk, IBlockState oldState, IBlockState newState, int flags, CallbackInfo ci)
    {
        this.ut$pathNodeCache.invalidateAround(pos.getX(), pos.getY(), pos.getZ());
    }
}
