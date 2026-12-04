
package cosmicpvp.enchantments.data;

import java.util.ArrayList;
import java.util.List;

import cosmicpvp.enchantments.CustomEnchantment;
import cosmicpvp.enchantments.ModEnchantments;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

public class CustomEnchantmentData {

    private static final String DATA_KEY = "cosmicpvp_enchantments";

    public static void addEnchantment(
        ItemStack stack,
        CustomEnchantment enchantment,
        int level
    ) {
        if (level < 1 || level > enchantment.getMaxLevel()) {
            throw new IllegalArgumentException("Invalid enchantment level");
        }

        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> {
            CompoundTag enchantments = tag.getCompound(DATA_KEY);
            enchantments.putInt(enchantment.getId(), level);
            tag.put(DATA_KEY, enchantments);
        });
    }

    public static List<AppliedEnchantment> getEnchantments(ItemStack stack) {
        List<AppliedEnchantment> result = new ArrayList<>();

        CustomData data = stack.get(DataComponents.CUSTOM_DATA);

        if (data == null) {
            return result;
        }

        CompoundTag root = data.copyTag();

        if (!root.contains(DATA_KEY)) {
            return result;
        }

        CompoundTag enchantments = root.getCompound(DATA_KEY);

        for (CustomEnchantment enchantment : ModEnchantments.getAll()) {
            if (enchantments.contains(enchantment.getId())) {
                int level = enchantments.getInt(enchantment.getId());

                result.add(new AppliedEnchantment(enchantment, level));
            }
        }

        return result;
    }
}
