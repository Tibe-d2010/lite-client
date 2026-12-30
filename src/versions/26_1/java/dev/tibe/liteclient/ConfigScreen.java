package dev.tibe.liteclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

/**
 * Settings screen for Minecraft 26.1, 26.1.1 and 26.1.2.
 */
public class ConfigScreen extends ConfigScreenBase {
	public ConfigScreen(Screen parent) {
		super(parent);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(graphics, mouseX, mouseY, partialTick);
		drawOverlay(graphics);
	}
}
