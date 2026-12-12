package mod.acgaming.universaltweaks.tweaks.performance.chunkprimer.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.acgaming.universaltweaks.tweaks.performance.chunkprimer.UTChunkPrimerData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Copies the primer in one pass on its first read and feeds air to the vanilla loop afterwards
@Mixin(Chunk.class)
public abstract class UTChunkPrimerCopyMixin
{
    @Shadow
    @Final
    private ExtendedBlockStorage[] storageArrays;

    @Shadow
    @Final
    private World world;

    @Unique
    private boolean ut$primerCopied;

    @WrapOperation(method = "<init>(Lnet/minecraft/world/World;Lnet/minecraft/world/chunk/ChunkPrimer;II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/ChunkPrimer;getBlockState(III)Lnet/minecraft/block/state/IBlockState;"))
    private IBlockState utCopyPrimer(ChunkPrimer primer, int x, int y, int z, Operation<IBlockState> original)
    {
        if (this.ut$primerCopied) return Blocks.AIR.getDefaultState();
        Object data = UTChunkPrimerData.getData(primer);
        if (data == null) return original.call(primer, x, y, z);
        this.ut$primerCopied = true;
        this.ut$copy(data);
        return Blocks.AIR.getDefaultState();
    }

    @Unique
    private void ut$copy(Object data)
    {
        char[] chars = data instanceof char[] ? (char[]) data : null;
        int[] ints = data instanceof int[] ? (int[]) data : null;
        boolean skyLight = this.world.provider.hasSkyLight();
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
                        lastState = Block.BLOCK_STATE_IDS.getByValue(id);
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
