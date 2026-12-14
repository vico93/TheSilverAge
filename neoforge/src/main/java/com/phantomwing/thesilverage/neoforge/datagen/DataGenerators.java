package com.phantomwing.thesilverage.neoforge.datagen;

import com.phantomwing.thesilverage.TheSilverAge;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = TheSilverAge.MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        ModDatapackProvider.gather(event);
        event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK));
    }

    // Subscribe to the Client event: its full-client environment runs the server-side
    // providers (recipes/loot/tags) fine alongside the model providers.
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        // NeoForge also generates minecraft:lodestone and minecraft:glistering_melon_slice in the global
        // registry. Give our overrides and unlocks their own lookup while writing to the same pack root.
        var recipes = event.subpack("", registries -> registries.gatherFor(TheSilverAge.MOD_ID, "minecraft")
                .recipe(ModRecipeProvider::new)
                .advancement(ModAdvancementProvider::new));
        recipes.addProvider(ModRecipeTagsProvider::new);

        event.addProvider(ModDamageTypeTagsProvider::new);
        event.addProvider(ModDataMapProvider::new);
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModBiomeTagsProvider::new);
        event.addProvider(ModEntityTypeTagsProvider::new);
        event.addProvider(ModGlobalLootModifierProvider::new);
        event.addProvider(ModVillagerTradeProvider::new);

        // MUST be registered LAST: mirrors every neoforge:conditions into fabric:load_conditions.
        event.addProvider(FabricConditionsProvider::new);
    }
}
