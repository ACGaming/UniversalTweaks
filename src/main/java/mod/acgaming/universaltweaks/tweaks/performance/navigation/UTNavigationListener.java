package mod.acgaming.universaltweaks.tweaks.performance.navigation;

import net.minecraft.pathfinding.PathNavigate;

public interface UTNavigationListener
{
    void ut$updateNavigation(PathNavigate navigation);

    void ut$removeNavigation(PathNavigate navigation);
}
