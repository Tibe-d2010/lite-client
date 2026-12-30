package dev.tibe.liteclient.mixin;

import com.mojang.renderpearl.api.commands.RenderPass;
import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.renderer.CloudRenderer;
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
			method = "render(Lnet/minecraft/client/CloudStatus;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void liteclient$reduceClouds(CloudStatus status, RenderPass pass, CallbackInfo ci) {
		if (LiteClientConfig.get().effectiveReduceClouds()) {
			ci.cancel();
		}
	}
}
