package mod.acgaming.universaltweaks.tweaks.performance.collisions.mixin;

import java.util.List;
import javax.annotation.Nullable;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldType;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Based on Lithium's entity.collisions block sweeper by JellySquid
@Mixin(World.class)
public abstract class UTFastBlockCollisionsMixin
{
    @Shadow
    public abstract WorldBorder getWorldBorder();

    @Shadow
    public abstract boolean isInsideWorldBorder(Entity entityToCheck);

    @Shadow
    public abstract boolean isBlockLoaded(BlockPos pos);

    @Shadow
    public abstract Chunk getChunk(int chunkX, int chunkZ);

    @Shadow
    @Final
    public boolean isRemote;

    @Shadow
    public abstract WorldType getWorldType();

    @Unique
    private boolean ut$hasVanillaBlockAccess()
    {
        Class<?> worldClass = this.getClass();
        return this.isRemote ? ut$isVanillaClientWorld(worldClass) : worldClass == WorldServer.class || worldClass == WorldServerMulti.class;
    }

    // WorldClient is client-only, so the reference to it must not exist on dedicated servers
    @SideOnly(Side.CLIENT)
    @Unique
    private boolean ut$isVanillaClientWorld(Class<?> worldClass)
    {
        return worldClass == WorldClient.class;
    }

    @Inject(method = "getCollisionBoxes(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;ZLjava/util/List;)Z", at = @At("HEAD"), cancellable = true)
    private void utFastBlockCollisions(@Nullable Entity entityIn, AxisAlignedBB aabb, boolean breakOnFirst, @Nullable List<AxisAlignedBB> outList, CallbackInfoReturnable<Boolean> cir)
    {
        // The breakOnFirst variant fires Forge's collision event per block and must stay vanilla
        if (breakOnFirst || outList == null || this.getWorldType() == WorldType.DEBUG_ALL_BLOCK_STATES || !this.ut$hasVanillaBlockAccess()) return;
        this.ut$collectBlockCollisions(entityIn, aabb, outList);
        cir.setReturnValue(!outList.isEmpty());
    }

    @Unique
    private void ut$collectBlockCollisions(@Nullable Entity entity, AxisAlignedBB aabb, List<AxisAlignedBB> outList)
    {
        World world = (World) (Object) this;
        int minX = MathHelper.floor(aabb.minX) - 1;
        int maxX = MathHelper.ceil(aabb.maxX) + 1;
        int minY = MathHelper.floor(aabb.minY) - 1;
        int maxY = MathHelper.ceil(aabb.maxY) + 1;
        int minZ = MathHelper.floor(aabb.minZ) - 1;
        int maxZ = MathHelper.ceil(aabb.maxZ) + 1;
        WorldBorder border = this.getWorldBorder();
        boolean wasOutsideBorder = entity != null && entity.isOutsideBorder();
        boolean insideBorder = entity != null && this.isInsideWorldBorder(entity);
        IBlockState stone = Blocks.STONE.getDefaultState();
        IBlockState air = Blocks.AIR.getDefaultState();
        BlockPos.PooledMutableBlockPos pos = BlockPos.PooledMutableBlockPos.retain();

        try
        {
            Chunk chunk = null;
            for (int x = minX; x < maxX; ++x)
            {
                for (int z = minZ; z < maxZ; ++z)
                {
                    boolean edgeX = x == minX || x == maxX - 1;
                    boolean edgeZ = z == minZ || z == maxZ - 1;
                    if (edgeX && edgeZ) continue;
                    int topY = edgeX || edgeZ ? maxY - 1 : maxY;
                    if (minY >= topY || !this.isBlockLoaded(pos.setPos(x, 64, z))) continue;

                    if (entity != null && wasOutsideBorder == insideBorder) entity.setOutsideBorder(!insideBorder);

                    if (insideBorder && !border.contains(pos))
                    {
                        for (int y = minY; y < topY; ++y)
                        {
                            stone.addCollisionBoxToList(world, pos.setPos(x, y, z), aabb, outList, entity, false);
                        }
                        continue;
                    }

                    if (chunk == null || chunk.x != x >> 4 || chunk.z != z >> 4) chunk = this.getChunk(x >> 4, z >> 4);
                    boolean directAccess = chunk.getClass() == Chunk.class;
                    ExtendedBlockStorage[] sections = chunk.getBlockStorageArray();

                    for (int y = Math.max(minY, 0); y < topY && y < 256; ++y)
                    {
                        IBlockState state;
                        if (directAccess)
                        {
                            int sectionIndex = y >> 4;
                            ExtendedBlockStorage section = sectionIndex < sections.length ? sections[sectionIndex] : null;
                            if (section == null)
                            {
                                y |= 15;
                                continue;
                            }
                            state = section.get(x & 15, y & 15, z & 15);
                        }
                        else
                        {
                            state = chunk.getBlockState(pos.setPos(x, y, z));
                        }
                        if (state == air) continue;
                        state.addCollisionBoxToList(world, pos.setPos(x, y, z), aabb, outList, entity, false);
                    }
                }
            }
        }
        finally
        {
            pos.release();
        }
    }
}
