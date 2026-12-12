package mod.acgaming.universaltweaks.tweaks.performance.entitycollisions;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import mod.acgaming.universaltweaks.config.UTConfigTweaks;

public class UTEntityCollisionClasses
{
    public static final int NONE = 0;
    public static final int SOLID = 1;
    // Item entities only get collision boxes from the item entities tweak while its runtime physics toggle is enabled
    public static final int ITEM_PHYSICS = 2;

    // Solidity is decided by which class overrides these methods, which an accessor cannot tell, so only their runtime names are needed
    private static final String COLLISION_BOUNDING_BOX = ObfuscationReflectionHelper.findMethod(Entity.class, "func_70046_E", AxisAlignedBB.class).getName();
    private static final String COLLISION_BOX = ObfuscationReflectionHelper.findMethod(Entity.class, "func_70114_g", AxisAlignedBB.class, Entity.class).getName();

    private static final ClassValue<Integer> SOLID_KIND = new ClassValue<Integer>()
    {
        @Override
        protected Integer computeValue(Class<?> type)
        {
            return kind(type, COLLISION_BOUNDING_BOX);
        }
    };

    private static final ClassValue<Integer> PUSHING_KIND = new ClassValue<Integer>()
    {
        @Override
        protected Integer computeValue(Class<?> type)
        {
            return kind(type, COLLISION_BOX, Entity.class);
        }
    };

    public static int getSolidKind(Entity entity)
    {
        return SOLID_KIND.get(entity.getClass());
    }

    public static boolean pushesEntities(Entity entity)
    {
        int kind = PUSHING_KIND.get(entity.getClass());
        return kind == SOLID || kind == ITEM_PHYSICS && isItemPhysicsEnabled();
    }

    public static boolean isItemPhysicsEnabled()
    {
        return UTConfigTweaks.ITEMS.ITEM_ENTITIES.utItemEntitiesToggle && UTConfigTweaks.ITEMS.ITEM_ENTITIES.utIEPhysicsToggle;
    }

    // Unresolvable classes count as solid so they always take the vanilla path
    private static int kind(Class<?> type, String name, Class<?>... parameters)
    {
        try
        {
            Class<?> declaring = type.getMethod(name, parameters).getDeclaringClass();
            if (declaring == Entity.class) return NONE;
            return declaring == EntityItem.class ? ITEM_PHYSICS : SOLID;
        }
        catch (Throwable throwable)
        {
            return SOLID;
        }
    }
}
