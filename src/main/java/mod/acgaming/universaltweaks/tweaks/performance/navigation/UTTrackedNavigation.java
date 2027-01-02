package mod.acgaming.universaltweaks.tweaks.performance.navigation;

import javax.annotation.Nullable;

import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathNavigate;

public interface UTTrackedNavigation
{
    @Nullable
    UTNavigationListener ut$getListener();

    void ut$setListener(@Nullable UTNavigationListener listener);

    boolean ut$isTracked();

    void ut$setTracked(boolean tracked);

    EntityLiving ut$getEntity();

    default void ut$syncTracking()
    {
        UTNavigationListener listener = this.ut$getListener();
        if (listener != null && (((PathNavigate) this).getPath() != null) != this.ut$isTracked())
        {
            listener.ut$updateNavigation((PathNavigate) this);
        }
    }
}
