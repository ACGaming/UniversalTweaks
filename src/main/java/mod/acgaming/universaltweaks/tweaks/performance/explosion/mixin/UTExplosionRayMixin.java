package mod.acgaming.universaltweaks.tweaks.performance.explosion.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Based on Lithium's world.explosions optimization by JellySquid
// Identity checks on BlockPos are valid because the world is not modified while rays are cast
@Mixin(Explosion.class)
public abstract class UTExplosionRayMixin
{
    @Unique
    private BlockPos ut$lastPos;

    @Unique
    private BlockPos ut$statePos;

    @Unique
    private IBlockState ut$state;

    @Unique
    private BlockPos ut$resistancePos;

    @Unique
    private float ut$resistance;

    @Inject(method = "doExplosionA", at = @At("HEAD"))
    private void utResetRayCache(CallbackInfo ci)
    {
        this.ut$lastPos = null;
        this.ut$statePos = null;
        this.ut$state = null;
        this.ut$resistancePos = null;
    }

    @WrapOperation(method = "doExplosionA", at = @At(value = "NEW", target = "(DDD)Lnet/minecraft/util/math/BlockPos;"))
    private BlockPos utReuseBlockPos(double x, double y, double z, Operation<BlockPos> original)
    {
        BlockPos last = this.ut$lastPos;
        if (last != null && last.getX() == MathHelper.floor(x) && last.getY() == MathHelper.floor(y) && last.getZ() == MathHelper.floor(z))
        {
            return last;
        }
        return this.ut$lastPos = original.call(x, y, z);
    }

    @WrapOperation(method = "doExplosionA", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getBlockState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;"))
    private IBlockState utCacheBlockState(World world, BlockPos pos, Operation<IBlockState> original)
    {
        if (pos == this.ut$statePos) return this.ut$state;
        this.ut$state = original.call(world, pos);
        this.ut$statePos = pos;
        return this.ut$state;
    }

    @WrapOperation(method = "doExplosionA", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getExplosionResistance(Lnet/minecraft/world/Explosion;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)F"))
    private float utCacheEntityResistance(Entity exploder, Explosion explosion, World world, BlockPos pos, IBlockState state, Operation<Float> original)
    {
        if (pos == this.ut$resistancePos) return this.ut$resistance;
        return this.ut$storeResistance(pos, original.call(exploder, explosion, world, pos, state));
    }

    @WrapOperation(method = "doExplosionA", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getExplosionResistance(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;Lnet/minecraft/world/Explosion;)F", remap = false))
    private float utCacheBlockResistance(Block block, World world, BlockPos pos, Entity exploder, Explosion explosion, Operation<Float> original)
    {
        if (pos == this.ut$resistancePos) return this.ut$resistance;
        return this.ut$storeResistance(pos, original.call(block, world, pos, exploder, explosion));
    }

    @Unique
    private float ut$storeResistance(BlockPos pos, float resistance)
    {
        this.ut$resistancePos = pos;
        this.ut$resistance = resistance;
        return resistance;
    }
}
