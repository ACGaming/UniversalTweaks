package mod.acgaming.universaltweaks.tweaks.performance.chunkprimer;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import javax.annotation.Nullable;

import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public class UTChunkPrimerData
{
    @Nullable
    private static final MethodHandle DATA_GETTER = findDataGetter();

    // Mods that extend block state ids change the storage type, in which case the vanilla path is used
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

    @Nullable
    public static char[] getData(ChunkPrimer primer)
    {
        if (DATA_GETTER == null || primer.getClass() != ChunkPrimer.class) return null;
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
