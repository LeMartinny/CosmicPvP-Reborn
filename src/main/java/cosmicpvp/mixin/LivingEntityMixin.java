
package cosmicpvp.mixin;

import cosmicpvp.enchantments.EnchantmentProcessor;
import cosmicpvp.enchantments.data.CustomEnchantmentData;
import cosmicpvp.enchantments.data.PlayerRageData;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @ModifyVariable(
        method = "hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0
    )
    private float cosmicpvp$modifyDamage(
        float originalDamage,
        DamageSource damageSource
    ) {

        // Reset Rage if a player receives a hit from another player.
        if ((Object) this instanceof ServerPlayer victim &&
            damageSource.getEntity() instanceof ServerPlayer) {

            ((PlayerRageData) victim)
                .cosmicpvp$getRageState()
                .onReceiveHit();
        }

        // Only players can activate our current custom enchantments.
        if (!(damageSource.getEntity() instanceof ServerPlayer attacker)) {
            return originalDamage;
        }

        ItemStack weapon = attacker.getMainHandItem();

        return EnchantmentProcessor.modifyDamage(
            attacker,
            (LivingEntity) (Object) this,
            weapon,
            CustomEnchantmentData.getEnchantments(weapon),
            originalDamage
        );
    }
}
