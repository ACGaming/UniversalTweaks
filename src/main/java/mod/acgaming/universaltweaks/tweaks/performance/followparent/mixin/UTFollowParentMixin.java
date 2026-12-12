package mod.acgaming.universaltweaks.tweaks.performance.followparent.mixin;

import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.passive.EntityAnimal;

import mod.acgaming.universaltweaks.config.UTConfigTweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityAIFollowParent.class)
public abstract class UTFollowParentMixin
{
    @Shadow
    EntityAnimal childAnimal;

    @Unique
    private int ut$searchCooldown = -1;

    @Inject(method = "shouldExecute", at = @At("HEAD"), cancellable = true)
    private void utThrottleParentSearch(CallbackInfoReturnable<Boolean> cir)
    {
        if (this.childAnimal.getGrowingAge() >= 0) return;
        int interval = UTConfigTweaks.PERFORMANCE.utBabyParentSearchInterval;
        // Random first delay spreads the searches of many babies over different ticks
        if (this.ut$searchCooldown < 0) this.ut$searchCooldown = this.childAnimal.getRNG().nextInt(interval);
        if (this.ut$searchCooldown-- > 0)
        {
            cir.setReturnValue(false);
            return;
        }
        this.ut$searchCooldown = interval - 1;
    }
}
