package mod.acgaming.universaltweaks.tweaks.performance.pathfollow;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

import net.minecraft.pathfinding.PathNodeType;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

// Only valid while a single pathFollow call runs: world, entity and node processor cannot change in between
public class UTNodeTypeCache
{
    private final List<SizedCache> caches = new ArrayList<>(2);
    private boolean active;

    private static boolean isCacheable(int y)
    {
        return y >= -2048 && y < 2048;
    }

    private static long pack(int x, int y, int z)
    {
        return ((long) x & 0x3FFFFFFL) << 38 | ((long) y & 0xFFFL) << 26 | ((long) z & 0x3FFFFFFL);
    }

    public void begin()
    {
        this.active = true;
    }

    public void end()
    {
        this.active = false;
        for (SizedCache cache : this.caches)
        {
            if (!cache.types.isEmpty()) cache.types.clear();
        }
    }

    @Nullable
    public PathNodeType get(int x, int y, int z, int sizeX, int sizeY, int sizeZ)
    {
        if (!this.active || !isCacheable(y)) return null;
        SizedCache cache = this.find(sizeX, sizeY, sizeZ, false);
        return cache == null ? null : cache.types.get(pack(x, y, z));
    }

    public void put(int x, int y, int z, int sizeX, int sizeY, int sizeZ, PathNodeType type)
    {
        if (!this.active || !isCacheable(y) || type == null) return;
        this.find(sizeX, sizeY, sizeZ, true).types.put(pack(x, y, z), type);
    }

    private SizedCache find(int sizeX, int sizeY, int sizeZ, boolean create)
    {
        for (SizedCache cache : this.caches)
        {
            if (cache.sizeX == sizeX && cache.sizeY == sizeY && cache.sizeZ == sizeZ) return cache;
        }
        if (!create) return null;
        SizedCache cache = new SizedCache(sizeX, sizeY, sizeZ);
        this.caches.add(cache);
        return cache;
    }

    private static class SizedCache
    {
        private final int sizeX;
        private final int sizeY;
        private final int sizeZ;
        private final Long2ObjectOpenHashMap<PathNodeType> types = new Long2ObjectOpenHashMap<>();

        private SizedCache(int sizeX, int sizeY, int sizeZ)
        {
            this.sizeX = sizeX;
            this.sizeY = sizeY;
            this.sizeZ = sizeZ;
        }
    }
}
