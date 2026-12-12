package mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.world.chunk.Chunk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.UTEntityCollisionClasses;
import mod.acgaming.universaltweaks.tweaks.performance.entitycollisions.UTSolidEntityCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Chunk.class)
public abstract class UTChunkSolidEntityMixin implements UTSolidEntityCounter
{
    @Unique
    private int ut$solidEntities;

    @Unique
    private int ut$itemPhysicsEntities;

    @Override
    public int ut$getSolidEntityCount()
    {
        return this.ut$solidEntities;
    }

    @Override
    public int ut$getItemPhysicsEntityCount()
    {
        return this.ut$itemPhysicsEntities;
    }

    @WrapOperation(method = "addEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ClassInheritanceMultiMap;add(Ljava/lang/Object;)Z"))
    private boolean utCountAddedSolidEntity(ClassInheritanceMultiMap<Entity> entities, Object entity, Operation<Boolean> original)
    {
        boolean added = original.call(entities, entity);
        if (added) this.ut$count((Entity) entity, 1);
        return added;
    }

    @WrapOperation(method = "removeEntityAtIndex", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ClassInheritanceMultiMap;remove(Ljava/lang/Object;)Z"))
    private boolean utCountRemovedSolidEntity(ClassInheritanceMultiMap<Entity> entities, Object entity, Operation<Boolean> original)
    {
        boolean removed = original.call(entities, entity);
        if (removed) this.ut$count((Entity) entity, -1);
        return removed;
    }

    @Unique
    private void ut$count(Entity entity, int delta)
    {
        int kind = UTEntityCollisionClasses.getSolidKind(entity);
        if (kind == UTEntityCollisionClasses.SOLID) this.ut$solidEntities = Math.max(0, this.ut$solidEntities + delta);
        else if (kind == UTEntityCollisionClasses.ITEM_PHYSICS) this.ut$itemPhysicsEntities = Math.max(0, this.ut$itemPhysicsEntities + delta);
    }
}
