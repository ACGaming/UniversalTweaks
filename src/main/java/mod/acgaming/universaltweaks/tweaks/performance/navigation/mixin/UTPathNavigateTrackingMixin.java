package mod.acgaming.universaltweaks.tweaks.performance.navigation.mixin;

import javax.annotation.Nullable;

import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathNavigate;

import mod.acgaming.universaltweaks.tweaks.performance.navigation.UTNavigationListener;
import mod.acgaming.universaltweaks.tweaks.performance.navigation.UTTrackedNavigation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Courtesy of 2No2Name and JellySquid (Lithium, entity.inactive_navigations)
@Mixin(PathNavigate.class)
public abstract class UTPathNavigateTrackingMixin implements UTTrackedNavigation
{
    @Shadow
    protected EntityLiving entity;

    @Unique
    @Nullable
    private UTNavigationListener ut$listener;

    @Unique
    private boolean ut$tracked;

    @Override
    public UTNavigationListener ut$getListener()
    {
        return this.ut$listener;
    }

    @Override
    public void ut$setListener(UTNavigationListener listener)
    {
        this.ut$listener = listener;
    }

    @Override
    public boolean ut$isTracked()
    {
        return this.ut$tracked;
    }

    @Override
    public void ut$setTracked(boolean tracked)
    {
        this.ut$tracked = tracked;
    }

    @Override
    public EntityLiving ut$getEntity()
    {
        return this.entity;
    }

    @Inject(method = "setPath", at = @At("RETURN"))
    private void utSyncOnSetPath(CallbackInfoReturnable<Boolean> cir)
    {
        this.ut$syncTracking();
    }

    @Inject(method = {"clearPath", "updatePath"}, at = @At("RETURN"))
    private void utSyncOnPathChange(CallbackInfo ci)
    {
        this.ut$syncTracking();
    }
}
