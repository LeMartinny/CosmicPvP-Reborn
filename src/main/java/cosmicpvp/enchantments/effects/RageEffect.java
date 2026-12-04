package cosmicpvp.enchantments.effects;

import cosmicpvp.enchantments.data.PlayerRageData;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.server.level.ServerPlayer;

import cosmicpvp.enchantments.CustomEnchantment;
import cosmicpvp.enchantments.ModEnchantments;
import net.minecraft.world.item.ItemStack;

public class RageEffect implements EnchantmentEffect {

    @Override
    public CustomEnchantment getEnchantment() {
        return ModEnchantments.RAGE;
    }

    @Override
    public float modifyDamage(
        ServerPlayer attacker,
        LivingEntity target,
        ItemStack weapon,
        int level,
        float currentDamage
    ) {
        PlayerRageData data = (PlayerRageData) attacker;

        data.cosmicpvp$getRageState()
            .registerHit(target.getUUID(), attacker.level().getGameTime());

        int combo = data.cosmicpvp$getRageState().getCombo();

        float multiplier = calculateMultiplier(combo, level);

        return currentDamage * multiplier;
    }
    public float calculateMaxMultiplier(int enchantmentLevel) {
        if (enchantmentLevel < 1 ||
            enchantmentLevel > ModEnchantments.RAGE.getMaxLevel()) {
            throw new IllegalArgumentException("Invalid Rage level");
        }

        return 1.4f + (0.1f * enchantmentLevel);
    }

    public float calculateMultiplier(int combo, int enchantmentLevel) {
        if (combo < 1) return 1.0f;

        float maxMultiplier = calculateMaxMultiplier(enchantmentLevel);
        float multiplier = 1.0f + (0.1f * (combo - 1));

        return Math.min(multiplier, maxMultiplier);
    }
}