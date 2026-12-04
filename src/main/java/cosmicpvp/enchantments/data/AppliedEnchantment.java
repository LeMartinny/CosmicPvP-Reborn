package cosmicpvp.enchantments.data;

import cosmicpvp.enchantments.CustomEnchantment;

public class AppliedEnchantment {

    private final CustomEnchantment enchantment;
    private final int level;

    public AppliedEnchantment(CustomEnchantment enchantment, int level) {
        if (enchantment == null) {
            throw new IllegalArgumentException("Enchantment cannot be null");
        }

        if (level < 1 || level > enchantment.getMaxLevel()) {
            throw new IllegalArgumentException("Invalid enchantment level");
        }

        this.enchantment = enchantment;
        this.level = level;
    }

    public CustomEnchantment getEnchantment() {
        return enchantment;
    }

    public int getLevel() {
        return level;
    }
}