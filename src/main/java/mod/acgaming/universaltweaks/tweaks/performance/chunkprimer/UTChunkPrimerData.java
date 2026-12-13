package mod.acgaming.universaltweaks.tweaks.performance.chunkprimer;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import javax.annotation.Nullable;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.registries.GameData;

import mod.acgaming.universaltweaks.UniversalTweaks;

public class UTChunkPrimerData
{
    // Resolved when the class first loads, which only happens once chunk generation starts and all blocks are registered
    @Nullable
    private static final MethodHandle DATA_GETTER = resolve();

    @Nullable
    public static Object getData(ChunkPrimer primer)
    {
        if (primer.getClass() != ChunkPrimer.class) return null;
        if (DATA_GETTER == null) return null;
        try
        {
            return (Object) DATA_GETTER.invokeExact(primer);
        }
        catch (Throwable throwable)
        {
            return null;
        }
    }

    // Mods like REID keep the vanilla char[] but store block states in their own int[], so find the array that actually receives writes
    @Nullable
    private static MethodHandle resolve()
    {
        MethodHandle getter = findDataGetter();
        if (getter == null) UniversalTweaks.LOGGER.warn("Fast Chunk Primer Copy disabled: unsupported chunk primer storage");
        return getter;
    }

    @Nullable
    private static MethodHandle findDataGetter()
    {
        try
        {
            ChunkPrimer primer = new ChunkPrimer();
            IBlockState state = Blocks.STONE.getDefaultState();
            primer.setBlockState(1, 2, 3, state);
            if (primer.getBlockState(1, 2, 3) != state) return null;
            int index = 1 << 12 | 3 << 8 | 2;
            int id = GameData.getBlockStateIDMap().get(state);

            for (Field field : ChunkPrimer.class.getDeclaredFields())
            {
                if (Modifier.isStatic(field.getModifiers())) continue;
                Class<?> type = field.getType();
                if (type != char[].class && type != int[].class) continue;
                field.setAccessible(true);
                Object array = field.get(primer);
                if (array == null) continue;
                int stored = array instanceof char[] ? ((char[]) array)[index] : ((int[]) array)[index];
                if (stored != id) continue;
                if (type == int[].class) UniversalTweaks.LOGGER.info("Fast Chunk Primer Copy: using extended block state storage");
                return MethodHandles.lookup().unreflectGetter(field).asType(MethodType.methodType(Object.class, ChunkPrimer.class));
            }
        }
        catch (Throwable ignored) {}
        return null;
    }
}
