package cosmicpvp.enchantments.effects;
import net.minecraft.server.level.ServerPlayer;
import cosmicpvp.enchantments.CustomEnchantment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface EnchantmentEffect {

    CustomEnchantment getEnchantment();

    float modifyDamage(
        ServerPlayer attacker,
        LivingEntity target,
        ItemStack weapon,
        int level,
        float currentDamage
    );
}