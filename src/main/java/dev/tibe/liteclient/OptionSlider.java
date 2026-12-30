package dev.tibe.liteclient;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;
import java.util.function.IntFunction;

/**
 * Vanilla slider that steps through whole numbers between min and max.
 */
public class OptionSlider extends AbstractSliderButton {
	private final int min;
	private final int max;
	private final IntFunction<Component> label;
	private final Consumer<Integer> onChange;

	public OptionSlider(int x, int y, int width, int height, int min, int max, int step, int initial, IntFunction<Component> label, Consumer<Integer> onChange) {
		super(x, y, width, height, Component.empty(), toFraction(initial, min, max, step));
		this.min = min;
		this.max = max;
		this.label = label;
		this.onChange = onChange;
		updateMessage();
	}

	private static double toFraction(int value, int min, int max, int step) {
		int clamped = Math.clamp(value, min, max);
		int snapped = Math.round((float) (clamped - min) / step) * step + min;
		return (double) (snapped - min) / (max - min);
	}

	public int getIntValue() {
		int raw = min + (int) Math.round(value * (max - min));
		return Math.clamp(raw, min, max);
	}

	@Override
	protected void updateMessage() {
		setMessage(label.apply(getIntValue()));
	}

	@Override
	protected void applyValue() {
		onChange.accept(getIntValue());
	}
}
