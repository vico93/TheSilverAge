package com.phantomwing.thesilverage.platform.fabric;

import com.phantomwing.thesilverage.client.ModItemColors;
import com.phantomwing.thesilverage.client.ModItemProperties;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

/** Fabric impl of ClientPlatform (@ExpectPlatform). */
public final class ClientPlatformImpl {
    private ClientPlatformImpl() {
    }

    public static void registerItemProperties() {
        Registry.register(BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
                ModItemProperties.MOON_PHASE, ModItemProperties.MoonPhaseProperty.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE,
                ModItemColors.LUNAR_EVENT, ModItemColors.LunarEventTint.MAP_CODEC);
    }
}
