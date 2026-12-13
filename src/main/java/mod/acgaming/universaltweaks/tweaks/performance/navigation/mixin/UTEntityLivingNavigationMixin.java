package mod.acgaming.universaltweaks.tweaks.performance.navigation.mixin;

import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathNavigate;

import mod.acgaming.universaltweaks.tweaks.performance.navigation.UTTrackedNavigation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityLiving.class)
public abstract class UTEntityLivingNavigationMixin
{
    @Shadow
    protected PathNavigate navigator;

    // Catches modded navigations that write currentPath directly instead of calling the hooked methods
    @Inject(method = "updateEntityActionState", at = @At(value = "INVOKE", target = "Lnet/minecraft/pathfinding/PathNavigate;onUpdateNavigation()V"))
    private void utSyncNavigationTracking(CallbackInfo ci)
    {
        if (this.navigator != null)
        {
            ((UTTrackedNavigation) this.navigator).ut$syncTracking();
        }
    }
}
