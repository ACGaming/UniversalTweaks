package mod.acgaming.universaltweaks.tweaks.performance.navigation.mixin;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.pathfinding.PathWorldListener;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import mod.acgaming.universaltweaks.tweaks.performance.navigation.UTNavigationListener;
import mod.acgaming.universaltweaks.tweaks.performance.navigation.UTTrackedNavigation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Courtesy of 2No2Name and JellySquid (Lithium, entity.inactive_navigations)
@Mixin(PathWorldListener.class)
public abstract class UTPathWorldListenerMixin implements UTNavigationListener
{
    @Unique
    private final ReferenceOpenHashSet<PathNavigate> ut$activeNavigations = new ReferenceOpenHashSet<>();

    @Unique
    private final List<PathNavigate> ut$pendingUpdates = new ArrayList<>();

    @Unique
    private boolean ut$iterating;

    @Shadow
    protected abstract boolean didBlockChange(World worldIn, BlockPos pos, IBlockState oldState, IBlockState newState);

    @Inject(method = "onEntityAdded", at = @At("TAIL"))
    private void utTrackOnEntityAdded(Entity entityIn, CallbackInfo ci)
    {
        if (entityIn instanceof EntityLiving)
        {
            PathNavigate navigation = ((EntityLiving) entityIn).getNavigator();
            if (navigation != null)
            {
                ((UTTrackedNavigation) navigation).ut$setListener(this);
                ((UTTrackedNavigation) navigation).ut$setTracked(false);
                this.ut$updateNavigation(navigation);
            }
        }
    }

    @Inject(method = "onEntityRemoved", at = @At("TAIL"))
    private void utUntrackOnEntityRemoved(Entity entityIn, CallbackInfo ci)
    {
        if (entityIn instanceof EntityLiving)
        {
            PathNavigate navigation = ((EntityLiving) entityIn).getNavigator();
            if (navigation != null)
            {
                this.ut$removeNavigation(navigation);
            }
        }
    }

    /**
     * @author 2No2Name, JellySquid
     * @reason Only checks the navigations that currently have a path instead of every one in the world
     */
    @Overwrite
    public void notifyBlockUpdate(World worldIn, BlockPos pos, IBlockState oldState, IBlockState newState, int flags)
    {
        if (this.ut$activeNavigations.isEmpty() || !this.didBlockChange(worldIn, pos, oldState, newState)) return;

        this.ut$iterating = true;
        try
        {
            for (PathNavigate navigation : this.ut$activeNavigations)
            {
                if (navigation.canUpdatePathOnTimeout()) continue;
                Path path = navigation.getPath();
                if (path == null || path.isFinished() || path.getCurrentPathLength() == 0) continue;
                PathPoint pathPoint = path.getFinalPathPoint();
                EntityLiving entity = ((UTTrackedNavigation) navigation).ut$getEntity();
                double distanceSq = pos.distanceSq((pathPoint.x + entity.posX) / 2.0D, (pathPoint.y + entity.posY) / 2.0D, (pathPoint.z + entity.posZ) / 2.0D);
                int remaining = path.getCurrentPathLength() - path.getCurrentPathIndex();
                if (distanceSq < (double) (remaining * remaining))
                {
                    navigation.updatePath();
                }
            }
        }
        finally
        {
            this.ut$iterating = false;
            this.ut$applyPendingUpdates();
        }
    }

    @Override
    public void ut$updateNavigation(PathNavigate navigation)
    {
        if (this.ut$iterating)
        {
            this.ut$pendingUpdates.add(navigation);
            return;
        }
        UTTrackedNavigation tracked = (UTTrackedNavigation) navigation;
        if (navigation.getPath() != null && tracked.ut$getListener() == this)
        {
            this.ut$activeNavigations.add(navigation);
            tracked.ut$setTracked(true);
        }
        else
        {
            this.ut$activeNavigations.remove(navigation);
            tracked.ut$setTracked(false);
        }
    }

    @Override
    public void ut$removeNavigation(PathNavigate navigation)
    {
        UTTrackedNavigation tracked = (UTTrackedNavigation) navigation;
        if (tracked.ut$getListener() == this) tracked.ut$setListener(null);
        if (this.ut$iterating)
        {
            this.ut$pendingUpdates.add(navigation);
            return;
        }
        this.ut$activeNavigations.remove(navigation);
        tracked.ut$setTracked(false);
    }

    @Unique
    private void ut$applyPendingUpdates()
    {
        if (this.ut$pendingUpdates.isEmpty()) return;
        PathNavigate[] pending = this.ut$pendingUpdates.toArray(new PathNavigate[0]);
        this.ut$pendingUpdates.clear();
        for (PathNavigate navigation : pending)
        {
            this.ut$updateNavigation(navigation);
        }
    }
}
