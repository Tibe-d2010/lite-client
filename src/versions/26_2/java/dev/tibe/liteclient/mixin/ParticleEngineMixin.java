package dev.tibe.liteclient.mixin;

import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Render-only mixin. Every particle that reaches the particle engine goes
 * through add(). Cancelling here drops the particle before it ever exists on
 * the client. The server is not told anything.
 */
@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
	@Inject(method = "add", at = @At("HEAD"), cancellable = true)
	private void liteclient$limitParticles(Particle particle, CallbackInfo ci) {
		if (LiteClientConfig.shouldSkipParticle()) {
			ci.cancel();
		}
	}
}
