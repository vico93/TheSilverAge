package com.phantomwing.thesilverage.platform.neoforge;

import com.phantomwing.thesilverage.client.ModItemColors;
import com.phantomwing.thesilverage.client.ModItemProperties;
import dev.architectury.registry.client.neoforge.ClientRegistryEntries;
import net.minecraft.client.core.registries.ClientRegistries;

// NeoForge implementation of ClientPlatform.
public final class ClientPlatformImpl {
    private ClientPlatformImpl() {
    }

    public static void registerItemProperties() {
        // Queue the codecs for the matching NeoForge RegisterEvent, including in client datagen.
        ClientRegistryEntries.register(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
                () -> ModItemProperties.MOON_PHASE, () -> ModItemProperties.MoonPhaseProperty.MAP_CODEC);
        ClientRegistryEntries.register(ClientRegistries.ITEM_TINT_SOURCE_TYPE,
                () -> ModItemColors.LUNAR_EVENT, () -> ModItemColors.LunarEventTint.MAP_CODEC);
    }
}
