package com.phantomwing.thesilverage.neoforge.datagen;

import com.phantomwing.thesilverage.armor.ModTrimMaterials;
import com.phantomwing.thesilverage.combat.ModDamageTypes;
import com.phantomwing.thesilverage.neoforge.world.ModBiomeModifiers;
import com.phantomwing.thesilverage.sound.ModSoundTypes;
import com.phantomwing.thesilverage.world.ModFeatures;
import com.phantomwing.thesilverage.world.ModPlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import net.neoforged.neoforge.registries.NeoForgeRegistries;


/** World-layer datapack registry entries; wired in DataGenerators. */
public final class ModDatapackProvider {
    public static void gather(DatapackRegistryGatherer registries) {
        registries.add(Registries.BLOCK_SOUND_SET, ModSoundTypes::bootstrap)
                .add(Registries.TRIM_MATERIAL, ModTrimMaterials::bootstrap)
                .add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap)
                .add(Registries.FEATURE, ModFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap);
    }

    private ModDatapackProvider() {
    }
}
