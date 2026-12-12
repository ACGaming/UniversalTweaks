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
    private static volatile ParsedSettings ut$lastSettings;

    @WrapOperation(method = "decorate", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/gen/ChunkGeneratorSettings$Factory;jsonToFactory(Ljava/lang/String;)Lnet/minecraft/world/gen/ChunkGeneratorSettings$Factory;"))
    private ChunkGeneratorSettings.Factory utCacheFactory(String json, Operation<ChunkGeneratorSettings.Factory> original)
    {
        ParsedSettings last = ut$lastSettings;
        if (last != null && last.json.equals(json)) return last.factory;
        ChunkGeneratorSettings.Factory factory = original.call(json);
        ut$lastSettings = new ParsedSettings(json, factory);
        return factory;
    }

    @Unique
    private static final class ParsedSettings
    {
        private final String json;
        private final ChunkGeneratorSettings.Factory factory;

        private ParsedSettings(String json, ChunkGeneratorSettings.Factory factory)
        {
            this.json = json;
            this.factory = factory;
        }
    }
}
