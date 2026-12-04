
package cosmicpvp.enchantments;

import java.util.List;

import cosmicpvp.enchantments.data.AppliedEnchantment;
import cosmicpvp.enchantments.effects.EnchantmentEffect;
import cosmicpvp.enchantments.effects.ModEnchantmentEffects;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.AxeItem;

public class EnchantmentProcessor {

    public static float modifyDamage(
        ServerPlayer attacker,
        LivingEntity target,
        ItemStack weapon,
        List<AppliedEnchantment> enchantments,
        float baseDamage
    ) {
        float damage = baseDamage;

        for (AppliedEnchantment applied : enchantments) {

            CustomEnchantment enchantment = applied.getEnchantment();

            if (!enchantment.isEnabled()) {
                continue;
            }

            if (!isApplicable(enchantment, weapon)) {
                continue;
            }

            EnchantmentEffect effect =
                ModEnchantmentEffects.getEffect(enchantment.getId());

            if (effect == null) {
                continue;
            }

            damage = effect.modifyDamage(
                attacker,
                target,
                weapon,
                applied.getLevel(),
                damage
            );
        }

        return damage;
    }

    private static boolean isApplicable(
        CustomEnchantment enchantment,
        ItemStack weapon
    ) {
        for (AppliesTo type : enchantment.getCanBeAppliedTo()) {

            if (type == AppliesTo.SWORD &&
                weapon.getItem() instanceof SwordItem) {
                return true;
            }

            if (type == AppliesTo.AXE &&
                weapon.getItem() instanceof AxeItem) {
                return true;
            }
        }

        return false;
    }
}
