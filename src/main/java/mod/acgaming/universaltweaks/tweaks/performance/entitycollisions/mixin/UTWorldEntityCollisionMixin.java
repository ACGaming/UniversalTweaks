package mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.mixin;

import java.util.Collections;
import java.util.List;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.UTEntityCollisionClasses;
import mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.UTSolidEntityCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Only boats, minecarts, shulkers and modded entities overriding the collision box methods can contribute boxes
@Mixin(World.class)
public abstract class UTWorldEntityCollisionMixin
{
    @Shadow
    public abstract IChunkProvider getChunkProvider();

    @WrapOperation(method = "getCollisionBoxes(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;)Ljava/util/List;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getEntitiesWithinAABBExcludingEntity(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;)Ljava/util/List;"))
    private List<Entity> utSkipEntityCollisionSearch(World world, Entity entityIn, AxisAlignedBB bb, Operation<List<Entity>> original)
    {
        if (entityIn == null || UTEntityCollisionClasses.pushesEntities(entityIn) || this.ut$hasSolidEntitiesNear(bb)) return original.call(world, entityIn, bb);
        return Collections.emptyList();
    }

    @Unique
    private boolean ut$hasSolidEntitiesNear(AxisAlignedBB bb)
    {
        int minX = MathHelper.floor((bb.minX - World.MAX_ENTITY_RADIUS) / 16.0D);
        int maxX = MathHelper.floor((bb.maxX + World.MAX_ENTITY_RADIUS) / 16.0D);
        int minZ = MathHelper.floor((bb.minZ - World.MAX_ENTITY_RADIUS) / 16.0D);
        int maxZ = MathHelper.floor((bb.maxZ + World.MAX_ENTITY_RADIUS) / 16.0D);
        IChunkProvider provider = this.getChunkProvider();
        boolean itemPhysics = UTEntityCollisionClasses.isItemPhysicsEnabled();

        for (int x = minX; x <= maxX; ++x)
        {
            for (int z = minZ; z <= maxZ; ++z)
            {
                Chunk chunk = provider.getLoadedChunk(x, z);
                if (chunk == null) continue;
                UTSolidEntityCounter counter = (UTSolidEntityCounter) chunk;
                if (counter.ut$getSolidEntityCount() > 0 || itemPhysics && counter.ut$getItemPhysicsEntityCount() > 0) return true;
            }
        }
        return false;
    }
}
