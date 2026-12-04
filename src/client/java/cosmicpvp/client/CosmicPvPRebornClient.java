package cosmicpvp.client;

import cosmicpvp.client.enchantments.CustomEnchantmentTooltip;
import net.fabricmc.api.ClientModInitializer;

public class CosmicPvPRebornClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		CustomEnchantmentTooltip.register();
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
	}
}