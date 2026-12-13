package mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.WalkNodeProcessor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldServer;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodeCache;
import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodeCacheHolder;
import mod.acgaming.universaltweaks.tweaks.performance.pathnodecache.UTPathNodePurity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WalkNodeProcessor.class)
public abstract class UTWalkNodeProcessorCacheMixin
{
    @Unique
    private boolean ut$impure;

    @WrapMethod(method = "getPathNodeType(Lnet/minecraft/world/IBlockAccess;III)Lnet/minecraft/pathfinding/PathNodeType;")
    private PathNodeType utCachedPathNodeType(IBlockAccess access, int x, int y, int z, Operation<PathNodeType> original)
    {
        // Subclasses may override getPathNodeTypeRaw, and ChunkCache returns air outside its region
        if (((Object) this).getClass() != WalkNodeProcessor.class || !(access instanceof WorldServer) || !UTPathNodeCache.isCacheable(y)) return original.call(access, x, y, z);
        WorldServer world = (WorldServer) access;
        if (!world.isCallingFromMinecraftThread()) return original.call(access, x, y, z);

        UTPathNodeCache cache = ((UTPathNodeCacheHolder) world).ut$getPathNodeCache();
        PathNodeType cached = cache.get(x, y, z);
        if (cached != null) return cached;

        this.ut$impure = false;
        PathNodeType type = original.call(access, x, y, z);
        if (!this.ut$impure && type != null) cache.put(x, y, z, type);
        return type;
    }

    @WrapOperation(method = {"getPathNodeTypeRaw", "checkNeighborBlocks"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getAiPathNodeType(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/EntityLiving;)Lnet/minecraft/pathfinding/PathNodeType;", remap = false))
    private PathNodeType utTrackPurity(Block block, IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving entity, Operation<PathNodeType> original)
    {
        if (!UTPathNodePurity.isPure(block)) this.ut$impure = true;
        return original.call(block, state, world, pos, entity);
    }
}
