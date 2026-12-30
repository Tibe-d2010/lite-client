package dev.tibe.liteclient;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entry point. Loads the config, registers the keys and the HUD element.
 * Nothing here talks to a server.
 *
 * Small API differences between Minecraft 26.x releases (key type, screen
 * access, HUD signature) are kept in Compat, which exists once per version
 * family under src/versions.
 */
public class LiteClient implements ClientModInitializer {
	public static final String MOD_ID = "lite-client";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final KeyMapping.Category CATEGORY =
			KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

	private static KeyMapping openConfigKey;
	private static KeyMapping toggleBoostKey;

	@Override
	public void onInitializeClient() {
		LiteClientConfig.load();

		openConfigKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.lite-client.open_config",
				Compat.KEY_TYPE,
				InputConstants.KEY_RSHIFT,
				CATEGORY));

		toggleBoostKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.lite-client.toggle_boost",
				Compat.KEY_TYPE,
				InputConstants.KEY_F8,
				CATEGORY));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openConfigKey.consumeClick()) {
				if (Compat.currentScreen(client) == null) {
					Compat.setScreen(client, new ConfigScreen(null));
				}
			}

			while (toggleBoostKey.consumeClick()) {
				LiteClientConfig cfg = LiteClientConfig.get();
				cfg.boost = !cfg.boost;
				cfg.save();

				if (client.player != null) {
					Component message = Component.translatable(cfg.boost
							? "lite-client.message.boost_on"
							: "lite-client.message.boost_off");
					// Action bar text, drawn by this client only. It is not sent anywhere.
					client.player.sendOverlayMessage(message.copy().withStyle(ChatFormatting.GRAY));
				}
			}
		});

		Compat.registerHud();
	}
}
