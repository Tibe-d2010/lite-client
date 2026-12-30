package dev.tibe.liteclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Settings screen built only from vanilla Minecraft widgets. The layout and
 * drawing live here; each version family supplies a tiny ConfigScreen subclass
 * that overrides extractRenderState with that version's parameter list.
 */
public abstract class ConfigScreenBase extends Screen {
	private static final int ROW_WIDTH = 300;
	private static final int ROW_HEIGHT = 22;
	private static final int ROW_GAP = 6;
	private static final int FIRST_ROW_Y = 56;

	protected final Screen parent;

	protected ConfigScreenBase(Screen parent) {
		super(Component.translatable("lite-client.screen.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		LiteClientConfig cfg = LiteClientConfig.get();
		int left = (this.width - ROW_WIDTH) / 2;
		int sliderWidth = ROW_WIDTH;
		int y = FIRST_ROW_Y;

		// Particle amount: 100% down to 0%, in steps of 5.
		addRenderableWidget(new OptionSlider(left, y, sliderWidth, 20, 0, 100, 5, cfg.particlePercent,
				value -> Component.translatable("lite-client.option.particles", value),
				value -> {
					cfg.particlePercent = value;
					cfg.save();
				}));
		y += ROW_HEIGHT + ROW_GAP;

		addRenderableWidget(Checkbox.builder(Component.translatable("lite-client.option.weather"), this.font)
				.pos(left, y)
				.maxWidth(ROW_WIDTH)
				.selected(cfg.skipWeather)
				.onValueChange((checkbox, selected) -> {
					cfg.skipWeather = selected;
					cfg.save();
				})
				.build());
		y += ROW_HEIGHT + ROW_GAP;

		// Mob distance: off (0) up to 256 blocks, in steps of 8.
		addRenderableWidget(new OptionSlider(left, y, sliderWidth, 20, 0, 256, 8, cfg.mobDistance,
				value -> value == 0
						? Component.translatable("lite-client.option.mob_distance_off")
						: Component.translatable("lite-client.option.mob_distance", value + " blocks"),
				value -> {
					cfg.mobDistance = value;
					cfg.save();
				}));
		y += ROW_HEIGHT + ROW_GAP;

		// Small entities: off (0) up to 256 blocks, in steps of 8.
		addRenderableWidget(new OptionSlider(left, y, sliderWidth, 20, 0, 256, 8, cfg.smallDistance,
				value -> value == 0
						? Component.translatable("lite-client.option.small_distance_off")
						: Component.translatable("lite-client.option.small_distance", value + " blocks"),
				value -> {
					cfg.smallDistance = value;
					cfg.save();
				}));
		y += ROW_HEIGHT + ROW_GAP;

		addRenderableWidget(Checkbox.builder(Component.translatable("lite-client.option.reduce_fog"), this.font)
				.pos(left, y)
				.maxWidth(ROW_WIDTH)
				.selected(cfg.reduceFog)
				.onValueChange((checkbox, selected) -> {
					cfg.reduceFog = selected;
					cfg.save();
				})
				.build());
		y += ROW_HEIGHT + ROW_GAP;

		addRenderableWidget(Checkbox.builder(Component.translatable("lite-client.option.reduce_clouds"), this.font)
				.pos(left, y)
				.maxWidth(ROW_WIDTH)
				.selected(cfg.reduceClouds)
				.onValueChange((checkbox, selected) -> {
					cfg.reduceClouds = selected;
					cfg.save();
				})
				.build());
		y += ROW_HEIGHT + ROW_GAP;

		addRenderableWidget(Checkbox.builder(Component.translatable("lite-client.option.boost"), this.font)
				.pos(left, y)
				.maxWidth(ROW_WIDTH)
				.selected(cfg.boost)
				.onValueChange((checkbox, selected) -> {
					cfg.boost = selected;
					cfg.save();
				})
				.build());
		y += ROW_HEIGHT + ROW_GAP;

		addRenderableWidget(Checkbox.builder(Component.translatable("lite-client.option.hud"), this.font)
				.pos(left, y)
				.maxWidth(ROW_WIDTH)
				.selected(cfg.showHud)
				.onValueChange((checkbox, selected) -> {
					cfg.showHud = selected;
					cfg.save();
				})
				.build());

		int buttonY = this.height - 32;
		addRenderableWidget(Button.builder(Component.translatable("lite-client.option.done"), button -> this.onClose())
				.bounds(left + (ROW_WIDTH - 120) / 2, buttonY, 120, 20)
				.build());
	}

	/**
	 * Draws the title and the Boost note. Called from the version-specific
	 * extractRenderState override, whose parameter list differs between 26.x.
	 */
	protected void drawOverlay(GuiGraphicsExtractor graphics) {
		Component title = Component.translatable("lite-client.screen.title");
		graphics.text(this.font, title, (this.width - this.font.width(title)) / 2, 24, 0xFFFFFFFF, true);

		if (LiteClientConfig.get().boost) {
			Component note = Component.translatable("lite-client.screen.boost_active");
			graphics.text(this.font, note, (this.width - this.font.width(note)) / 2, 38, 0xFFE6D8A8, true);
		}
	}

	@Override
	public void onClose() {
		LiteClientConfig.get().save();
		Compat.setScreen(this.minecraft, this.parent);
	}
}
