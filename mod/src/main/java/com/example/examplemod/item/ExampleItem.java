package com.example.examplemod.item;

// TEMPLATE: Change the package to match your mod's package structure.

import com.example.examplemod.ExampleMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

// ExampleItem is a simple right-clickable item that logs a message.
// Use this as a starting point — copy and modify it for each new item type you need.
//
// TEMPLATE: Rename this class to match your item's function (e.g. "MagicWandItem").
public class ExampleItem extends Item {

    // Items.Properties controls stack size, durability, food, tool tier, etc.
    // Pass properties in from ModItems so each registered instance can differ.
    public ExampleItem(Properties properties) {
        super(properties);
    }

    // Called when the player right-clicks while holding this item.
    // hand is either MAIN_HAND or OFF_HAND.
    // Returns SUCCESS (swing arm + cooldown) or PASS (do nothing).
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Always check isClientSide before running any server logic (effects, data, etc.).
        // Client-side: only play sounds or particles.
        if (!level.isClientSide()) {
            // TEMPLATE: Replace this with your item's server-side behavior.
            ExampleMod.LOGGER.info("ExampleItem used by {}", player.getName().getString());

            // Example: give the player a 5-second cooldown on this item so it can't be spammed.
            // The cooldown is tracked per item class. Remove if you don't want a cooldown.
            player.getCooldowns().addCooldown(this, 100); // 100 ticks = 5 seconds
        }

        // PASS = item is not "consumed" (no swing animation, no cooldown applied by the caller).
        // SUCCESS = swing animation plays and the caller respects your cooldown.
        return InteractionResultHolder.success(stack);
    }

    // Adds lines to the item tooltip shown when the player hovers over it in their inventory.
    // Translation keys for these strings go in assets/<modid>/lang/en_us.json.
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        // Component.translatable() looks up a string in the lang file using the key.
        // TEMPLATE: Add or change the translation key to match your item.
        tooltipComponents.add(Component.translatable("item.examplemod.example_item.tooltip"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
