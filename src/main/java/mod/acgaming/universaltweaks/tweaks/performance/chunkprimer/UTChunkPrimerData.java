package mod.acgaming.universaltweaks.tweaks.performance.chunkprimer;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import javax.annotation.Nullable;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import mod.acgaming.universaltweaks.UniversalTweaks;

public class UTChunkPrimerData
{
    @Nullable
    private static final MethodHandle DATA_GETTER = findDataGetter();
    private static volatile Boolean usable;

    @Nullable
    private static MethodHandle findDataGetter()
    {
        try
        {
            Field field = ObfuscationReflectionHelper.findField(ChunkPrimer.class, "field_177860_a");
            if (field.getType() != char[].class) return null;
            return MethodHandles.lookup().unreflectGetter(field);
        }
        catch (Throwable throwable)
        {
            return null;
        }
    }

    // Mods like REID keep the char[] field but store block states elsewhere, so verify where a written state ends up
    private static boolean selfTest()
    {
        if (DATA_GETTER == null) return false;
        try
        {
            ChunkPrimer primer = new ChunkPrimer();
            IBlockState state = Blocks.STONE.getDefaultState();
            primer.setBlockState(1, 2, 3, state);
            char[] data = (char[]) DATA_GETTER.invokeExact(primer);
            int index = 1 << 12 | 3 << 8 | 2;
            return data[index] == Block.BLOCK_STATE_IDS.get(state) && primer.getBlockState(1, 2, 3) == state;
        }
        catch (Throwable throwable)
        {
            return false;
        }
    }

    @Nullable
    public static char[] getData(ChunkPrimer primer)
    {
        if (primer.getClass() != ChunkPrimer.class) return null;
        Boolean ok = usable;
        if (ok == null)
        {
            ok = selfTest();
            usable = ok;
            if (!ok) UniversalTweaks.LOGGER.warn("Fast Chunk Primer Copy disabled: chunk primer storage is modified by another mod");
        }
        if (!ok) return null;
        try
        {
            return (char[]) DATA_GETTER.invokeExact(primer);
        }
        catch (Throwable throwable)
        {
            return null;
        }
    }
}
