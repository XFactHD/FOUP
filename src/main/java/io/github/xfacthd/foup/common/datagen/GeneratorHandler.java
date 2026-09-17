package io.github.xfacthd.foup.common.datagen;

import io.github.xfacthd.foup.Foup;
import io.github.xfacthd.foup.common.datagen.provider.FoupBlockLootProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupModelProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupBlockTagsProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupEntityTypeTagsProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupItemTagsProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupLanguageProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupRecipeProvider;
import io.github.xfacthd.foup.common.datagen.provider.FoupSpriteSourceProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;

@Mod(value = Foup.MOD_ID)
public final class GeneratorHandler {
    public GeneratorHandler(IEventBus modBus) {
        modBus.addListener(GeneratorHandler::onGatherData);
    }

    private static void onGatherData(GatherDataEvent.Client event) {
        event.createReloadableRegistryObjects(
                new RegistrySetBuilder()
                        .add(RecipeProvider.asBootstrap(FoupRecipeProvider::new))
                        .add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
                                new LootTableProvider.SubProviderEntry(FoupBlockLootProvider::new, LootContextParamSets.BLOCK)
                        )))
        );

        event.createProvider(FoupSpriteSourceProvider::new);
        event.createProvider(FoupModelProvider::new);
        event.createProvider(FoupLanguageProvider::new);

        event.createProvider(FoupBlockTagsProvider::new);
        event.createProvider(FoupItemTagsProvider::new);
        event.createProvider(FoupEntityTypeTagsProvider::new);
    }
}
