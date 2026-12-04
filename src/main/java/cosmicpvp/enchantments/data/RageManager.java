
package cosmicpvp.enchantments.data;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class RageManager {

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {

                PlayerRageData data = (PlayerRageData) player;

                data.cosmicpvp$getRageState()
                    .tick(player.level().getGameTime());
            }
        });
    }
}
