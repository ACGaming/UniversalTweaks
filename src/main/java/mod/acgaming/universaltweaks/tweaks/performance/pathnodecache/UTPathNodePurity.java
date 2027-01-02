package mod.acgaming.universaltweaks.tweaks.performance.pathnodecache;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

// A block is pure if its path node type only depends on block states, which is guaranteed for vanilla implementations
public class UTPathNodePurity
{
    private static final boolean DEOBF = FMLLaunchHandler.isDeobfuscatedEnvironment();

    private static final ClassValue<Boolean> PURE = new ClassValue<Boolean>()
    {
        @Override
        protected Boolean computeValue(Class<?> type)
        {
            try
            {
                return isVanilla(type.getMethod("getAiPathNodeType", IBlockState.class, IBlockAccess.class, BlockPos.class, EntityLiving.class))
                    && isVanilla(type.getMethod("getAiPathNodeType", IBlockState.class, IBlockAccess.class, BlockPos.class))
                    && isVanilla(type.getMethod("isBurning", IBlockAccess.class, BlockPos.class))
                    && isVanilla(type.getMethod(DEOBF ? "isPassable" : "func_176205_b", IBlockAccess.class, BlockPos.class));
            }
            catch (Throwable throwable)
            {
                return false;
            }
        }
    };

    private static boolean isVanilla(java.lang.reflect.Method method)
    {
        return method.getDeclaringClass().getName().startsWith("net.minecraft.");
    }

    public static boolean isPure(Block block)
    {
        return PURE.get(block.getClass());
    }
}
