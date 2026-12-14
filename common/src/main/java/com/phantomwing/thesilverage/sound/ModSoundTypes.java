package com.phantomwing.thesilverage.sound;

import com.phantomwing.thesilverage.TheSilverAge;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

/** The silver sound sets use vanilla's sound collections at a lower pitch. */
public final class ModSoundTypes {
    public static final ResourceKey<BlockSoundSet> SILVER = key("silver");
    public static final ResourceKey<BlockSoundSet> SILVER_GRATE = key("silver_grate");
    public static final ResourceKey<BlockSoundSet> SILVER_BULB = key("silver_bulb");
    public static final ResourceKey<BlockSoundSet> SILVER_CHAIN = key("silver_chain");
    public static final ResourceKey<BlockSoundSet> SILVER_LANTERN = key("silver_lantern");
    public static final ResourceKey<BlockSoundSet> SILVER_BARS = key("silver_bars");
    public static final ResourceKey<BlockSoundSet> SILVER_LIGHTNING_ROD = key("silver_lightning_rod");

    private ModSoundTypes() {
    }

    private static ResourceKey<BlockSoundSet> key(String name) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, TheSilverAge.resourceLocation(name));
    }

    public static void bootstrap(BootstrapContext<BlockSoundSet> context) {
        // Vanilla metal has a base pitch of 1.5, the other sets use 1.0.
        context.register(SILVER, new BlockSoundSet(1.0f, 1.5f * 0.9f, SoundEvents.METAL));
        context.register(SILVER_GRATE, new BlockSoundSet(1.0f, 0.8f, SoundEvents.COPPER_GRATE));
        context.register(SILVER_BULB, new BlockSoundSet(1.0f, 0.8f, SoundEvents.COPPER_BULB));
        context.register(SILVER_CHAIN, new BlockSoundSet(1.0f, 0.9f, SoundEvents.CHAIN));
        context.register(SILVER_LANTERN, new BlockSoundSet(1.0f, 0.9f, SoundEvents.LANTERN));
        context.register(SILVER_BARS, new BlockSoundSet(1.0f, 0.9f, SoundEvents.IRON));
        context.register(SILVER_LIGHTNING_ROD, new BlockSoundSet(1.0f, 0.8f, SoundEvents.COPPER));
    }
}
