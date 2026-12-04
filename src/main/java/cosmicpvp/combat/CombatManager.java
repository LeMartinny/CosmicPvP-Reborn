
package cosmicpvp.combat;

import cosmicpvp.combat.data.CombatState;
import cosmicpvp.combat.data.PlayerCombatData;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;

public final class CombatManager {

    private CombatManager() {}

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(CombatManager::onServerTick);
        ServerLivingEntityEvents.AFTER_DAMAGE.register(CombatManager::onAfterDamage);
    }

    private static void onServerTick(MinecraftServer server) {
        long currentTick = server.getTickCount();

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            PlayerCombatData data = (PlayerCombatData) player;
            CombatState state = data.cosmicpvp$getCombatState();

            if (state.tick(currentTick)) {
                player.sendSystemMessage(
                    Component.literal("You are now out of combat!")
                );
            }
        }
    }

    private static void onAfterDamage(
            LivingEntity entity,
            DamageSource source,
            float baseDamageTaken,
            float damageTaken,
            boolean blocked
    ) {

        if (!(entity instanceof ServerPlayer victim)) {
            return;
        }

        if (!(source.getEntity() instanceof ServerPlayer attacker)) {
            return;
        }

        if (attacker == victim) {
            return;
        }

        long currentTick = attacker.serverLevel().getServer().getTickCount();

        PlayerCombatData attackerData = (PlayerCombatData) attacker;
        PlayerCombatData victimData = (PlayerCombatData) victim;

        CombatState attackerState = attackerData.cosmicpvp$getCombatState();
        CombatState victimState = victimData.cosmicpvp$getCombatState();

        // Check whether they were already in combat.
        boolean attackerWasInCombat = attackerState.isInCombat();
        boolean victimWasInCombat = victimState.isInCombat();

        // Refresh both combat timers.
        attackerState.registerCombat(currentTick);
        victimState.registerCombat(currentTick);

        // Notify only when entering combat.
        if (!attackerWasInCombat) {
            attacker.sendSystemMessage(
                Component.literal("You are now in combat!")
            );
        }

        if (!victimWasInCombat) {
            victim.sendSystemMessage(
                Component.literal("You are now in combat!")
            );
        }
    }
}
