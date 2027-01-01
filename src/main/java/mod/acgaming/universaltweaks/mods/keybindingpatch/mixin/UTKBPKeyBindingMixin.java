package mod.acgaming.universaltweaks.mods.keybindingpatch.mixin;

import com.google.common.collect.ImmutableSet;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyBindingMap;

import com.kbp.client.api.IPatchedKeyBinding;
import com.kbp.client.impl.IKeyBindingImpl;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = KeyBinding.class, priority = 1100) // KBP overwrite has default (1000) priority
public abstract class UTKBPKeyBindingMixin implements IPatchedKeyBinding
{
    @Shadow
    private static @Final KeyBindingMap HASH;

    @Shadow
    public abstract int getKeyCode();

    @Shadow(remap = false)
    public abstract IKeyConflictContext getKeyConflictContext();

    /**
     * Implements <a href="https://github.com/Giant-Salted-Fish/Key-Binding-Patch/pull/23">Giant-Salted-Fish/Key-Binding-Patch#23</a>.
     *
     * @author phantamanta44
     * @reason KBP uses an overwrite, so we overwrite their overwrite
     */
    @Overwrite(remap = false)
    public boolean isActiveAndMatches(final int keyCode)
    {
        final ImmutableSet<Integer> cmb = getCmbKeys();
        if (keyCode == Keyboard.KEY_NONE || keyCode != getKeyCode() || !cmb.stream().allMatch(IKeyBindingImpl::isKeyDown) || !getKeyConflictContext().isActive())
        {
            return false;
        }

        // Check whether any higher-priority keybinds exist that occlude this one
        for (final KeyBinding okb : HASH.lookupAll(keyCode))
        {
            final ImmutableSet<Integer> ocmb = ((IPatchedKeyBinding) okb).getCmbKeys();
            if (ocmb.size() <= cmb.size() || !ocmb.containsAll(cmb)) continue;
            for (final Integer oKeyCode : ocmb)
            {
                if (!cmb.contains(oKeyCode) && IKeyBindingImpl.isKeyDown(oKeyCode))
                {
                    return false;
                }
            }
        }

        return true;
    }
}
