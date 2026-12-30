package dev.tibe.liteclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

/**
 * Settings screen for Minecraft 26.4 and 26.4.1.
 */
public class ConfigScreen extends ConfigScreenBase {
	public ConfigScreen(Screen parent) {
		super(parent);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		drawOverlay(graphics);
	}
}
