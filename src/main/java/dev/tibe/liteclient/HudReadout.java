package dev.tibe.liteclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/**
 * Small text readout in the top-left corner. Off by default.
 * Shared by all version families; each family's Compat adapts the HUD
 * interface and calls draw() once per frame.
 */
public final class HudReadout {
	private HudReadout() {
	}

	public static void draw(GuiGraphicsExtractor graphics) {
		// The HUD is drawn after the world in the same frame, so this is where the
		// per-frame hidden count is copied and then reset for the next frame.
		LiteClientConfig.endFrame();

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
