package cosmicpvp.enchantments.effects;

import java.util.List;

public class ModEnchantmentEffects {

    private static final List<EnchantmentEffect> EFFECTS = List.of(
        new RageEffect()
    );

    public static EnchantmentEffect getEffect(String enchantmentId) {
        for (EnchantmentEffect effect : EFFECTS) {
            if (effect.getEnchantment().getId().equals(enchantmentId)) {
                return effect;
            }
        }

        return null;
    }
}