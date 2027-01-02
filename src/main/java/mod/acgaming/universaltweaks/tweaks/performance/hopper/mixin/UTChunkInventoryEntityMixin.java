package mod.acgaming.universaltweaks.tweaks.performance.hopper.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.chunk.Chunk;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import mod.acgaming.universaltweaks.tweaks.performance.hopper.UTInventoryEntityCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Whether an entity is an inventory depends only on its class, so the count cannot go stale
@Mixin(Chunk.class)
public abstract class UTChunkInventoryEntityMixin implements UTInventoryEntityCounter
{
    @Unique
    private int ut$inventoryEntities;

    @Override
    public int ut$getInventoryEntityCount()
    {
        return this.ut$inventoryEntities;
    }

    @ModifyExpressionValue(method = "addEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ClassInheritanceMultiMap;add(Ljava/lang/Object;)Z"))
    private boolean utCountAddedInventoryEntity(boolean added, @Local(argsOnly = true) Entity entity)
    {
        if (added && entity instanceof IInventory) this.ut$inventoryEntities++;
        return added;
    }

    @ModifyExpressionValue(method = "removeEntityAtIndex", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ClassInheritanceMultiMap;remove(Ljava/lang/Object;)Z"))
    private boolean utCountRemovedInventoryEntity(boolean removed, @Local(argsOnly = true) Entity entity)
    {
        if (removed && entity instanceof IInventory) this.ut$inventoryEntities = Math.max(0, this.ut$inventoryEntities - 1);
        return removed;
    }
}
