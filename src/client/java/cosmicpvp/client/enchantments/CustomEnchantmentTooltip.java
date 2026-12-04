
package cosmicpvp.client.enchantments;

import cosmicpvp.enchantments.CustomEnchantment;
import cosmicpvp.enchantments.data.AppliedEnchantment;
import cosmicpvp.enchantments.data.CustomEnchantmentData;
import cosmicpvp.enchantments.rarity.EnchantmentRarity;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public class CustomEnchantmentTooltip {

    public static void register() {

        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {

            var enchantments = CustomEnchantmentData.getEnchantments(stack);

            if (enchantments.isEmpty()) {
                return;
            }

            lines.add(Component.literal("Custom Enchantments")
                .withStyle(ChatFormatting.GRAY));

            for (AppliedEnchantment applied : enchantments) {

                CustomEnchantment enchantment = applied.getEnchantment();

                ChatFormatting color = getColor(enchantment.getRarity());

                lines.add(Component.literal(
                    enchantment.formatDisplayName(applied.getLevel())
                ).withStyle(color));

                lines.add(Component.literal(
                    enchantment.getDescription()
                ).withStyle(ChatFormatting.GRAY));
            }
        });
    }

    private static ChatFormatting getColor(EnchantmentRarity rarity) {

        return switch (rarity) {
            case SIMPLE -> ChatFormatting.WHITE;
            case UNIQUE -> ChatFormatting.GREEN;
            case ELITE -> ChatFormatting.AQUA;
            case ULTIMATE -> ChatFormatting.YELLOW;
            case LEGENDARY -> ChatFormatting.GOLD;
            case SOUL -> ChatFormatting.RED;
        };
    }
}
