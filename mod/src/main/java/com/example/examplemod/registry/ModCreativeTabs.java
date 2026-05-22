package com.example.examplemod.registry;

// TEMPLATE: Change the package to match your mod.

import com.example.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// ModCreativeTabs declares the creative mode tab that groups your mod's items.
// Players see this tab when they open the creative inventory.
public class ModCreativeTabs {

    // Creative tabs use Registries.CREATIVE_MODE_TAB as their registry type.
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExampleMod.MODID);

    // TEMPLATE: Rename EXAMPLE_TAB and update the title/icon to suit your mod.
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB =
            CREATIVE_MODE_TABS.register("example_tab", () ->
                    CreativeModeTab.builder()
                            // Title shown at the top of the tab — translation key goes in en_us.json.
                            .title(Component.translatable("itemGroup.examplemod.example_tab"))
                            // Icon is the item displayed on the tab button itself.
                            .icon(() -> ModItems.EXAMPLE_ITEM.get().getDefaultInstance())
                            // displayItems() controls which items appear inside the tab.
                            // TEMPLATE: Add every item you want visible in creative mode here.
                            .displayItems((params, output) -> {
                                output.accept(ModItems.EXAMPLE_ITEM.get());
                                // output.accept(ModItems.MY_GEM.get());
                            })
                            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
