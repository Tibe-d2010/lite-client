package dev.tibe.liteclient.mixin;

import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Render-only mixin. Rain and snow are drawn as weather columns, not as normal
 * particles, so they are skipped at extraction time when the player turns
 * weather particles off. Fog, wetness and sound are not changed.
 */
@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherEffectRendererMixin {
	@Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
	private void liteclient$skipWeather(ClientLevel level, float partialTick, Vec3 cameraPos, WeatherRenderState state, CallbackInfo ci) {
		if (LiteClientConfig.get().effectiveSkipWeather()) {
			ci.cancel();
		}
	}
}
