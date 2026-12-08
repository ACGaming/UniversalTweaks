package mod.acgaming.universaltweaks.tweaks.items.undyingtotem.mixin;

import mod.acgaming.universaltweaks.config.UTConfigTweaks;

import mod.acgaming.universaltweaks.config.UTConfigTweaks.ItemsCategory.TotemInventoryActivationCategory.ActivationType;

import net.minecraft.entity.EntityLivingBase;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(EntityLivingBase.class)
public class UTTotemInventoryActivation
{
    /**
     * @author Invadermonky
     * @reason Allows the Totem of Undying to activate from anywhere in the player's inventory.
     *
     * @param original The original assignment. This should always be <code>null</code>.
     * @return The Totem ItemStack if found. If not found, this method should return <code>null</code>.
     *         <strong>DO NOT</strong> return <code>ItemStack.EMPTY</code> as it will break vanilla logic.
     */
    @ModifyVariable(method = "checkTotemDeathProtection", at = @At("STORE"), ordinal = 0)
    private @Nullable ItemStack utFindUndyingTotem(@Nullable ItemStack original)
    {
        @SuppressWarnings("DataFlowIssue")
        EntityLivingBase entityLiving = (EntityLivingBase) (Object) this;

        if(entityLiving instanceof EntityPlayer)
        {
            ActivationType type = UTConfigTweaks.ITEMS.UNDYING_TOTEM.utActivationType;
            EntityPlayer player = (EntityPlayer) entityLiving;

            if (type == ActivationType.HOTBAR)
            {
                for(int i = 0; i < 9; i++)
                {
                    if(player.inventory.currentItem == i) continue;

                    ItemStack stack = player.inventory.getStackInSlot(i);
                    if(!stack.isEmpty() && stack.getItem() == Items.TOTEM_OF_UNDYING)
                    {
                        ItemStack totem = stack.copy();
                        stack.shrink(1);
                        return totem;
                    }
                }
            }
            else if (type == ActivationType.INVENTORY)
            {
                for(int i = 0; i < player.inventory.getSizeInventory(); i++)
                {
                    ItemStack stack = player.inventory.getStackInSlot(i);
                    if(!stack.isEmpty() && stack.getItem() == Items.TOTEM_OF_UNDYING)
                    {
                        ItemStack totem = stack.copy();
                        stack.shrink(1);
                        return totem;
                    }
                }
            }
        }

        return original;
    }
}
