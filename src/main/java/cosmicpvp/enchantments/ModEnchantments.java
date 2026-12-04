package cosmicpvp.enchantments;

import cosmicpvp.enchantments.rarity.EnchantmentRarity;

public class ModEnchantments {
    public static final CustomEnchantment RAGE = new CustomEnchantment(
        "rage",
        "Rage",
        EnchantmentRarity.LEGENDARY,
        6,
        0,
        true,
        new AppliesTo[] {AppliesTo.SWORD,AppliesTo.AXE},
        "Every combo hit multiplies damage by 1.1x."
    );
    //AQUI DSP VAN TODOS LOS QUE CREEMOS JUJU
}
