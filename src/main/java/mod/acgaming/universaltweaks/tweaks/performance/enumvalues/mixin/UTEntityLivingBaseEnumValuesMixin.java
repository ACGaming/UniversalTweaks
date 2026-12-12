package mod.acgaming.universaltweaks.tweaks.performance.enumvalues.mixin;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;

import mod.acgaming.universaltweaks.tweaks.performance.enumvalues.UTEnumValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Courtesy of JellySquid (Lithium, alloc.enum_values)
@Mixin(EntityLivingBase.class)
public abstract class UTEntityLivingBaseEnumValuesMixin
{
    @Redirect(method = "onUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/EntityEquipmentSlot;values()[Lnet/minecraft/inventory/EntityEquipmentSlot;"))
    private EntityEquipmentSlot[] utCachedEquipmentSlots()
    {
        return UTEnumValues.EQUIPMENT_SLOTS;
    }
}
