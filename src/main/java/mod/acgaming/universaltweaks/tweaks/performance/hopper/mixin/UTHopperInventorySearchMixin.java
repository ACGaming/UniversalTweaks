package mod.acgaming.universaltweaks.tweaks.performance.hopper.mixin;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.hopper.UTInventoryEntityCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Without an inventory block, hoppers search for inventory entities every tick by testing every entity nearby
@Mixin(TileEntityHopper.class)
public abstract class UTHopperInventorySearchMixin
{
    @WrapOperation(method = "getInventoryAtPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getEntitiesInAABBexcluding(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;Lcom/google/common/base/Predicate;)Ljava/util/List;"))
    private static List<Entity> utSkipEmptyInventorySearch(World world, @Nullable Entity excluded, AxisAlignedBB box, @Nullable Predicate<? super Entity> predicate, Operation<List<Entity>> original)
    {
        if (predicate == EntitySelectors.HAS_INVENTORY && !ut$hasInventoryEntity(world, box)) return new ArrayList<>();
        return original.call(world, excluded, box, predicate);
    }

    // Covers the same chunks as World#getEntitiesInAABBexcluding
    @Unique
    private static boolean ut$hasInventoryEntity(World world, AxisAlignedBB box)
    {
        int minX = MathHelper.floor((box.minX - World.MAX_ENTITY_RADIUS) / 16.0D);
        int maxX = MathHelper.floor((box.maxX + World.MAX_ENTITY_RADIUS) / 16.0D);
        int minZ = MathHelper.floor((box.minZ - World.MAX_ENTITY_RADIUS) / 16.0D);
        int maxZ = MathHelper.floor((box.maxZ + World.MAX_ENTITY_RADIUS) / 16.0D);
        for (int x = minX; x <= maxX; ++x)
        {
            for (int z = minZ; z <= maxZ; ++z)
            {
                Chunk chunk = world.getChunkProvider().getLoadedChunk(x, z);
                if (chunk != null && ((UTInventoryEntityCounter) chunk).ut$getInventoryEntityCount() > 0) return true;
            }
        }
        return false;
    }
}
