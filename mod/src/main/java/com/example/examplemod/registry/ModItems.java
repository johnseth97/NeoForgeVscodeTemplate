package com.example.examplemod.registry;

// TEMPLATE: Change the package to match your mod.

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.ExampleItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// ModItems is where you declare every item your mod adds.
//
// NeoForge uses a "Deferred Register" pattern:
//   1. You create a DeferredRegister for a registry type (Items, Blocks, Effects, etc.)
//   2. You call register() to declare entries — the actual Item objects are created later.
//   3. You call ITEMS.register(modEventBus) in your main mod class to wire up the events.
//
// DeferredItem<T> is a holder that becomes valid once the game's registries are frozen.
// Always reference items through these holders (EXAMPLE_ITEM.get()) rather than storing
// raw Item references at class-load time.
public class ModItems {

    // DeferredRegister.Items is a convenient shorthand for DeferredRegister<Item>.
    // The string argument must match MODID exactly.
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ExampleMod.MODID);

    // --- Item Declarations --------------------------------------------------

    // EXAMPLE_ITEM: a simple right-clickable item.
    // Item.Properties() can be chained with modifiers:
    //   .stacksTo(1)          — make it unstackable (like a sword or tool)
    //   .durability(100)      — give it 100 uses before breaking
    //   .fireResistant()      — fireproof (like netherite gear)
    //   .food(...)            — make it edible
    //   .craftRemainder(...)  — leave an item behind after crafting (like a bucket)
    //
    // TEMPLATE: Rename EXAMPLE_ITEM and "example_item" to match your item.
    //           The registry name ("example_item") becomes the item ID: examplemod:example_item
    public static final DeferredItem<ExampleItem> EXAMPLE_ITEM =
            ITEMS.register("example_item", () -> new ExampleItem(new Item.Properties()));

    // TEMPLATE: Add more items here following the same pattern, for example:
    // public static final DeferredItem<Item> MY_GEM =
    //         ITEMS.register("my_gem", () -> new Item(new Item.Properties()));

    // -----------------------------------------------------------------------

    // Called from ExampleMod constructor — hooks this register into the mod event bus
    // so NeoForge knows to populate it during startup.
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
