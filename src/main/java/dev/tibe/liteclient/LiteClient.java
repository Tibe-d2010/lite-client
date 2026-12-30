package dev.tibe.liteclient;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entry point. Loads the config, registers the keys, the HUD element and
 * the frame counter reset. Nothing here talks to a server.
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
				InputConstants.Type.KEYBOARD,
				InputConstants.KEY_RSHIFT,
				CATEGORY));

		toggleBoostKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.lite-client.toggle_boost",
				InputConstants.Type.KEYBOARD,
				InputConstants.KEY_F8,
				CATEGORY));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openConfigKey.consumeClick()) {
				if (client.gui.screen() == null) {
					client.gui.setScreen(new ConfigScreen(null));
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

		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(MOD_ID, "readout"), new HudReadout());

		// Count how many entities were hidden in each frame.
		LevelExtractionEvents.END_EXTRACTION.register(context -> LiteClientConfig.endFrame());
	}

	/**
	 * Small text readout in the top-left corner. Off by default.
	 */
	private static final class HudReadout implements HudElement {
		@Override
		public void update(DeltaTracker deltaTracker) {
			// No per-tick state needed.
		}

		@Override
		public void extractRenderState(GuiGraphicsExtractor graphics) {
			LiteClientConfig cfg = LiteClientConfig.get();
			if (!cfg.showHud) {
				return;
			}

			Minecraft client = Minecraft.getInstance();
			if (client.player == null) {
				return;
			}

			String fpsLine = Component.translatable("lite-client.hud.fps", client.getFps()).getString();
			String hiddenLine = Component.translatable("lite-client.hud.hidden", LiteClientConfig.getLastHiddenCount()).getString();

			int width = Math.max(client.font.width(fpsLine), client.font.width(hiddenLine));
			int lineHeight = client.font.lineHeight;
			int x = 4;
			int y = 4;

			// Dark panel, white and light grey text for contrast.
			graphics.fill(x, y, x + width + 8, y + lineHeight * 2 + 7, 0xB014181D);
			graphics.text(client.font, fpsLine, x + 4, y + 3, 0xFFFFFFFF, false);
			graphics.text(client.font, hiddenLine, x + 4, y + 3 + lineHeight, 0xFFD6DEE8, false);
		}
	}
}
