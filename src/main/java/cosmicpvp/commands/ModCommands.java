
package cosmicpvp.commands;

import com.mojang.brigadier.CommandDispatcher;

import cosmicpvp.enchantments.ModEnchantments;
import cosmicpvp.enchantments.data.CustomEnchantmentData;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ModCommands {

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess, environment) -> {
                registerCommands(dispatcher);
            }
        );
    }

    private static void registerCommands(
        CommandDispatcher<CommandSourceStack> dispatcher
    ) {
        dispatcher.register(
            Commands.literal("giverage")
                .executes(context -> {

                    ServerPlayer player =
                        context.getSource().getPlayerOrException();

                    ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);

                    CustomEnchantmentData.addEnchantment(
                        sword,
                        ModEnchantments.RAGE,
                        6
                    );

                    if (!player.getInventory().add(sword)) {
                        player.drop(sword, false);
                    }

                    context.getSource().sendSuccess(
                        () -> Component.literal("You received a Rage 6 sword!"),
                        false
                    );

                    return 1;
                })
        );
    }
}
