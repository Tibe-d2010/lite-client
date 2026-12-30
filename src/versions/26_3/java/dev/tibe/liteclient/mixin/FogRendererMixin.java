package dev.tibe.liteclient.mixin;

import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Render-only mixin. Shortens the fog band after vanilla computes it, so less
 * of the screen is filled with fog. The fog colour is left alone.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
	private static final float LITECLIENT_FOG_END_SCALE = 0.65f;
	private static final float LITECLIENT_FOG_BAND_SCALE = 0.60f;

	@Inject(method = "setupFog", at = @At("RETURN"))
	private void liteclient$reduceFog(Camera camera, int i, DeltaTracker deltaTracker, float partialTick, ClientLevel level, boolean bl, CallbackInfoReturnable<FogData> cir) {
		if (!LiteClientConfig.get().effectiveReduceFog()) {
			return;
		}

		FogData fog = cir.getReturnValue();
		if (fog == null) {
			return;
		}

		fog.environmentalEnd *= LITECLIENT_FOG_END_SCALE;
		fog.renderDistanceEnd *= LITECLIENT_FOG_END_SCALE;
		fog.skyEnd *= LITECLIENT_FOG_END_SCALE;

		// Keep the start before the end so the fog stays a thin band.
		fog.environmentalStart = Math.min(fog.environmentalStart, fog.environmentalEnd * LITECLIENT_FOG_BAND_SCALE);
		fog.renderDistanceStart = Math.min(fog.renderDistanceStart, fog.renderDistanceEnd * LITECLIENT_FOG_BAND_SCALE);
	}
}
