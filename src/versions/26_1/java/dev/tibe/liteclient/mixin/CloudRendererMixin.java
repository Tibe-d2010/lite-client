package dev.tibe.liteclient.mixin;

import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.renderer.CloudRenderer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Render-only mixin. Skips the cloud draw call when cloud reduction is on.
 * Clouds are pure decoration; this does not change the world or the server.
 */
@Mixin(CloudRenderer.class)
public abstract class CloudRendererMixin {
	@Inject(
			method = "render(ILnet/minecraft/client/CloudStatus;FILnet/minecraft/world/phys/Vec3;JF)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void liteclient$reduceClouds(int i, CloudStatus status, float partialTick, int j, Vec3 cameraPos, long l, float f, CallbackInfo ci) {
		if (LiteClientConfig.get().effectiveReduceClouds()) {
			ci.cancel();
		}
	}
}
