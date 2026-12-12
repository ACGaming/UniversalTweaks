package mod.acgaming.universaltweaks.tweaks.performance.pathfollow.mixin;

import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.NodeProcessor;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.world.IBlockAccess;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.pathfollow.UTNodeTypeCache;
import mod.acgaming.universaltweaks.tweaks.performance.pathfollow.UTNodeTypeCacheHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PathNavigateGround.class)
public abstract class UTPathNavigateGroundNodeTypeMixin
{
    @WrapOperation(method = "isSafeToStandAt", at = @At(value = "INVOKE", target = "Lnet/minecraft/pathfinding/NodeProcessor;getPathNodeType(Lnet/minecraft/world/IBlockAccess;IIILnet/minecraft/entity/EntityLiving;IIIZZ)Lnet/minecraft/pathfinding/PathNodeType;"))
    private PathNodeType utCachedNodeType(NodeProcessor processor, IBlockAccess world, int x, int y, int z, EntityLiving entity, int sizeX, int sizeY, int sizeZ, boolean canBreakDoors, boolean canEnterDoors, Operation<PathNodeType> original)
    {
        if (!canBreakDoors || !canEnterDoors) return original.call(processor, world, x, y, z, entity, sizeX, sizeY, sizeZ, canBreakDoors, canEnterDoors);
        UTNodeTypeCache cache = ((UTNodeTypeCacheHolder) this).ut$getNodeTypeCache();
        PathNodeType type = cache.get(x, y, z, sizeX, sizeY, sizeZ);
        if (type == null)
        {
            type = original.call(processor, world, x, y, z, entity, sizeX, sizeY, sizeZ, canBreakDoors, canEnterDoors);
            cache.put(x, y, z, sizeX, sizeY, sizeZ, type);
        }
        return type;
    }
}
