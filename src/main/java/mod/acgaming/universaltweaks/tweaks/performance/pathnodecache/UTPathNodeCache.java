package mod.acgaming.universaltweaks.tweaks.performance.pathnodecache;

import javax.annotation.Nullable;

import net.minecraft.pathfinding.PathNodeType;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public class UTPathNodeCache
{
    private static final PathNodeType[] TYPES = PathNodeType.values();
    // getPathNodeType reads at most 2 blocks away from the queried position (e.g. the other half of a door)
    private static final int DEPENDENCY_RADIUS = 2;
    private static final int MAX_SECTIONS = 2048;

    private final Long2ObjectOpenHashMap<byte[]> sections = new Long2ObjectOpenHashMap<>();
    @Nullable
    private volatile Thread owner;
    private volatile boolean clearPending;

    private static long sectionKey(int sectionX, int sectionY, int sectionZ)
    {
        return ((long) sectionX & 0x3FFFFFL) << 26 | ((long) sectionZ & 0x3FFFFFL) << 4 | (sectionY & 0xF);
    }

    private static int index(int x, int y, int z)
    {
        return (y & 15) << 8 | (z & 15) << 4 | (x & 15);
    }

    public static boolean isCacheable(int y)
    {
        return y >= 0 && y < 256;
    }

    @Nullable
    public PathNodeType get(int x, int y, int z)
    {
        this.owner = Thread.currentThread();
        if (this.clearPending)
        {
            this.clearPending = false;
            this.sections.clear();
            return null;
        }
        byte[] section = this.sections.get(sectionKey(x >> 4, y >> 4, z >> 4));
        if (section == null) return null;
        int value = section[index(x, y, z)];
        return value == 0 ? null : TYPES[value - 1];
    }

    public void put(int x, int y, int z, PathNodeType type)
    {
        long key = sectionKey(x >> 4, y >> 4, z >> 4);
        byte[] section = this.sections.get(key);
        if (section == null)
        {
            if (this.sections.size() >= MAX_SECTIONS) this.sections.clear();
            section = new byte[4096];
            this.sections.put(key, section);
        }
        section[index(x, y, z)] = (byte) (type.ordinal() + 1);
    }

    // Changes from other threads cannot touch the map safely, so they drop the whole cache on the next read
    private boolean canInvalidateDirectly()
    {
        Thread currentOwner = this.owner;
        if (currentOwner == null) return false;
        if (currentOwner == Thread.currentThread()) return !this.sections.isEmpty();
        this.clearPending = true;
        return false;
    }

    public void invalidateAround(int x, int y, int z)
    {
        if (!this.canInvalidateDirectly()) return;
        int minSectionY = Math.max(0, (y - DEPENDENCY_RADIUS) >> 4);
        int maxSectionY = Math.min(15, (y + DEPENDENCY_RADIUS) >> 4);
        for (int sx = (x - DEPENDENCY_RADIUS) >> 4; sx <= (x + DEPENDENCY_RADIUS) >> 4; ++sx)
        {
            for (int sz = (z - DEPENDENCY_RADIUS) >> 4; sz <= (z + DEPENDENCY_RADIUS) >> 4; ++sz)
            {
                for (int sy = minSectionY; sy <= maxSectionY; ++sy)
                {
                    this.sections.remove(sectionKey(sx, sy, sz));
                }
            }
        }
    }

    public void invalidateChunkAndNeighbors(int chunkX, int chunkZ)
    {
        if (!this.canInvalidateDirectly()) return;
        for (int sx = chunkX - 1; sx <= chunkX + 1; ++sx)
        {
            for (int sz = chunkZ - 1; sz <= chunkZ + 1; ++sz)
            {
                for (int sy = 0; sy < 16; ++sy)
                {
                    this.sections.remove(sectionKey(sx, sy, sz));
                }
            }
        }
    }
}
