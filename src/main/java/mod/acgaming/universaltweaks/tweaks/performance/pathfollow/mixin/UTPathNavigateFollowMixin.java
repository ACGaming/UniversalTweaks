package mod.acgaming.universaltweaks.tweaks.performance.pathfollow.mixin;

import net.minecraft.pathfinding.PathNavigate;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import mod.acgaming.universaltweaks.tweaks.performance.pathfollow.UTNodeTypeCache;
import mod.acgaming.universaltweaks.tweaks.performance.pathfollow.UTNodeTypeCacheHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PathNavigate.class)
public abstract class UTPathNavigateFollowMixin implements UTNodeTypeCacheHolder
{
    @Unique
    private final UTNodeTypeCache ut$nodeTypeCache = new UTNodeTypeCache();

    @Override
    public UTNodeTypeCache ut$getNodeTypeCache()
    {
        return this.ut$nodeTypeCache;
    }

    @WrapMethod(method = "pathFollow")
    private void utCacheNodeTypesDuringPathFollow(Operation<Void> original)
    {
        this.ut$nodeTypeCache.begin();
        try
        {
            original.call();
        }
        finally
        {
            this.ut$nodeTypeCache.end();
        }
    }
}
