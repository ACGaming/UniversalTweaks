package mod.acgaming.universaltweaks.tweaks.performance.entitycollisions;

import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

public class UTEntityCollisionClasses
{
    private static final boolean DEOBF = FMLLaunchHandler.isDeobfuscatedEnvironment();

    private static final ClassValue<Boolean> HAS_SOLID_BOX = new ClassValue<Boolean>()
    {
        @Override
        protected Boolean computeValue(Class<?> type)
        {
            return overrides(type, DEOBF ? "getCollisionBoundingBox" : "func_70046_E");
        }
    };

    private static final ClassValue<Boolean> PUSHES_ENTITIES = new ClassValue<Boolean>()
    {
        @Override
        protected Boolean computeValue(Class<?> type)
        {
            return overrides(type, DEOBF ? "getCollisionBox" : "func_70114_g", Entity.class);
        }
    };

    public static boolean hasSolidBox(Entity entity)
    {
        return HAS_SOLID_BOX.get(entity.getClass());
    }

    public static boolean pushesEntities(Entity entity)
    {
        return PUSHES_ENTITIES.get(entity.getClass());
    }

    // Unresolvable classes count as overriding so they always take the vanilla path
    private static boolean overrides(Class<?> type, String name, Class<?>... parameters)
    {
        try
        {
            return type.getMethod(name, parameters).getDeclaringClass() != Entity.class;
        }
        catch (Throwable throwable)
        {
            return true;
        }
    }
}
