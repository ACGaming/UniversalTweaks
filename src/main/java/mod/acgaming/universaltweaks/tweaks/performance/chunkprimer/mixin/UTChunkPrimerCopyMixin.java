package mod.acgaming.universaltweaks.tweaks.performance.chunkprimer.mixin;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ObjectIntIdentityMap;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.registries.GameData;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import mod.acgaming.universaltweaks.tweaks.performance.chunkprimer.UTChunkPrimerData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Copies the primer in one pass right after the delegated constructor and skips the vanilla per-block loop
@Mixin(Chunk.class)
public abstract class UTChunkPrimerCopyMixin
{
    @Shadow
    @Final
    private ExtendedBlockStorage[] storageArrays;

    @Shadow
    @Final
    private World world;

    @Inject(method = "<init>(Lnet/minecraft/world/World;Lnet/minecraft/world/chunk/ChunkPrimer;II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;<init>(Lnet/minecraft/world/World;II)V", shift = At.Shift.AFTER))
    private void utCopyPrimer(World world, ChunkPrimer primer, int x, int z, CallbackInfo ci, @Share("primerCopied") LocalBooleanRef primerCopied)
    {
        Object data = UTChunkPrimerData.getData(primer);
        if (data == null) return;
        primerCopied.set(true);
        this.ut$copy(data);
    }

    @ModifyConstant(method = "<init>(Lnet/minecraft/world/World;Lnet/minecraft/world/chunk/ChunkPrimer;II)V", constant = @Constant(intValue = 16, ordinal = 0), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;<init>(Lnet/minecraft/world/World;II)V")), require = 0)
    private int utSkipVanillaCopy(int original, @Share("primerCopied") LocalBooleanRef primerCopied)
    {
        return primerCopied.get() ? 0 : original;
    }

    // Fallback in case another mod changed the loop bound, so the copied blocks are not overwritten
    @WrapOperation(method = "<init>(Lnet/minecraft/world/World;Lnet/minecraft/world/chunk/ChunkPrimer;II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/ChunkPrimer;getBlockState(III)Lnet/minecraft/block/state/IBlockState;"))
    private IBlockState utReadPrimer(ChunkPrimer primer, int x, int y, int z, Operation<IBlockState> original, @Share("primerCopied") LocalBooleanRef primerCopied)
    {
        return primerCopied.get() ? Blocks.AIR.getDefaultState() : original.call(primer, x, y, z);
    }

    @Unique
    private void ut$copy(Object data)
    {
        char[] chars = data instanceof char[] ? (char[]) data : null;
        int[] ints = data instanceof int[] ? (int[]) data : null;
        boolean skyLight = this.world.provider.hasSkyLight();
        ObjectIntIdentityMap<IBlockState> stateIds = GameData.getBlockStateIDMap();
        int lastId = 0;
        IBlockState lastState = null;

        for (int x = 0; x < 16; ++x)
        {
            for (int z = 0; z < 16; ++z)
            {
                int column = x << 12 | z << 8;
                for (int y = 0; y < 256; ++y)
                {
                    int id = chars != null ? chars[column | y] : ints[column | y];
                    if (id == 0) continue;
                    if (id != lastId || lastState == null)
                    {
                        lastId = id;
                        lastState = stateIds.getByValue(id);
                        if (lastState != null && lastState.getMaterial() == Material.AIR) lastState = null;
                    }
                    if (lastState == null) continue;

                    int section = y >> 4;
                    ExtendedBlockStorage storage = this.storageArrays[section];
                    if (storage == Chunk.NULL_BLOCK_STORAGE)
                    {
                        storage = new ExtendedBlockStorage(section << 4, skyLight);
                        this.storageArrays[section] = storage;
                    }
                    storage.set(x, y & 15, z, lastState);
                }
            }
        }
    }
}
