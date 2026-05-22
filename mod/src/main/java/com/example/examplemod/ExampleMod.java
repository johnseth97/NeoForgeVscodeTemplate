package com.example.examplemod;

// TEMPLATE: Change this package to match your mod's group ID + mod ID.
//           Example: "com.yourname.yourmod" — must match mod_group_id in gradle.properties.

import com.example.examplemod.registry.ModCreativeTabs;
import com.example.examplemod.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

// @Mod marks this class as the mod entry point.
// The string must exactly match mod_id in gradle.properties AND the MODID constant below.
@Mod(ExampleMod.MODID)
public class ExampleMod {

    // TEMPLATE: Change "examplemod" to match mod_id in gradle.properties.
    public static final String MODID = "examplemod";

    // SLF4J logger — use LOGGER.info/warn/error anywhere in your mod.
    public static final Logger LOGGER = LogUtils.getLogger();

    // NeoForge calls this constructor once during game startup, passing the mod-specific event bus.
    // Register all your DeferredRegisters here so they listen for the correct events.
    public ExampleMod(IEventBus modEventBus) {
        // Register items so they appear in the game.
        ModItems.register(modEventBus);

        // Register the creative tab so players can browse items in creative mode.
        ModCreativeTabs.register(modEventBus);

        // TEMPLATE: Add more registries here as your mod grows, e.g.:
        //   ModBlocks.register(modEventBus);
        //   ModSounds.register(modEventBus);
        //   ModEffects.register(modEventBus);

        LOGGER.info("{} loaded!", MODID);
    }
}
