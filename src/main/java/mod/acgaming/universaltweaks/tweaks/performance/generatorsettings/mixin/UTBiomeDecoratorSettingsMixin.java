package mod.acgaming.universaltweaks.tweaks.performance.generatorsettings.mixin;

import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.gen.ChunkGeneratorSettings;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Vanilla parses the generator options JSON again for every decorated chunk
@Mixin(BiomeDecorator.class)
public abstract class UTBiomeDecoratorSettingsMixin
{
    @Unique
    private static String ut$lastJson;

    @Unique
    private static ChunkGeneratorSettings.Factory ut$lastFactory;

    @WrapOperation(method = "decorate", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/gen/ChunkGeneratorSettings$Factory;jsonToFactory(Ljava/lang/String;)Lnet/minecraft/world/gen/ChunkGeneratorSettings$Factory;"))
    private ChunkGeneratorSettings.Factory utCacheFactory(String json, Operation<ChunkGeneratorSettings.Factory> original)
    {
        synchronized (BiomeDecorator.class)
        {
            if (ut$lastFactory != null && json.equals(ut$lastJson)) return ut$lastFactory;
            ChunkGeneratorSettings.Factory factory = original.call(json);
            ut$lastJson = json;
            ut$lastFactory = factory;
            return factory;
        }
    }
}
