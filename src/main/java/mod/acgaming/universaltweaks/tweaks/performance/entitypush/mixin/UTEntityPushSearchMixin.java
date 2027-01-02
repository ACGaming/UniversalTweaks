package mod.acgaming.universaltweaks.tweaks.performance.entitypush.mixin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

import com.google.common.base.Predicate;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.config.UTConfigTweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityLivingBase.class)
public abstract class UTEntityPushSearchMixin
{
    @Unique
    private List<Entity> ut$pushCandidates = Collections.emptyList();

    @Unique
    private int ut$pushSearchCooldown = -1;

    @WrapOperation(method = "collideWithNearbyEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getEntitiesInAABBexcluding(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;Lcom/google/common/base/Predicate;)Ljava/util/List;"))
    private List<Entity> utThrottlePushSearch(World world, Entity self, AxisAlignedBB bb, Predicate<? super Entity> predicate, Operation<List<Entity>> original)
    {
        if (world.isRemote || self instanceof EntityPlayer) return original.call(world, self, bb, predicate);

        int interval = UTConfigTweaks.PERFORMANCE.utEntityPushSearchInterval;
        // Random first delay spreads the searches of many entities over different ticks
        if (this.ut$pushSearchCooldown < 0) this.ut$pushSearchCooldown = world.rand.nextInt(interval);
        if (this.ut$pushSearchCooldown-- <= 0)
        {
            this.ut$pushSearchCooldown = interval - 1;
            List<Entity> found = original.call(world, self, bb, predicate);
            this.ut$pushCandidates = found.isEmpty() ? Collections.emptyList() : new ArrayList<>(found);
            return found;
        }

        if (this.ut$pushCandidates.isEmpty()) return this.ut$pushCandidates;
        List<Entity> touching = new ArrayList<>(this.ut$pushCandidates.size());
        for (Entity entity : this.ut$pushCandidates)
        {
            if (!entity.isDead && entity.world == world && entity.getEntityBoundingBox().intersects(bb) && predicate.apply(entity)) touching.add(entity);
        }
        return touching;
    }
}
