package dev.tibe.liteclient;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

/**
 * Small glue for Minecraft 26.1, 26.1.1 and 26.1.2.
 */
public final class Compat {
	public static final InputConstants.Type KEY_TYPE = InputConstants.Type.KEYSYM;

	private Compat() {
	}

	public static Screen currentScreen(Minecraft client) {
		return client.screen;
	}

	public static void setScreen(Minecraft client, Screen screen) {
		client.setScreen(screen);
	}

	public static void registerHud() {
		HudElementRegistry.addLast(
				Identifier.fromNamespaceAndPath(LiteClient.MOD_ID, "readout"),
				(graphics, deltaTracker) -> HudReadout.draw(graphics));
	}
}
