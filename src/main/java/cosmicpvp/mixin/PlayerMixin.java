package cosmicpvp.mixin;

import cosmicpvp.combat.data.CombatState;
import cosmicpvp.combat.data.PlayerCombatData;
import cosmicpvp.enchantments.data.PlayerRageData;
import cosmicpvp.enchantments.data.RageState;
import net.minecraft.world.entity.player.Player;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Player.class)
public abstract class PlayerMixin implements PlayerRageData, PlayerCombatData {

    @Unique
    private final RageState cosmicpvp$rageState = new RageState();

    @Unique
    private final CombatState cosmicpvp$combatState = new CombatState();

    @Override
    public RageState cosmicpvp$getRageState() {
        return cosmicpvp$rageState;
    }

    @Override
    public CombatState cosmicpvp$getCombatState() {
        return cosmicpvp$combatState;
    }
}
