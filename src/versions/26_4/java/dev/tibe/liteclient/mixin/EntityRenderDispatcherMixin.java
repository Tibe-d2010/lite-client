package dev.tibe.liteclient.mixin;

import dev.tibe.liteclient.LiteClientConfig;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Render-only mixin. This is the single place the client asks "should this
 * entity be drawn?". Returning false hides the entity on this screen only.
 * It does not remove the entity from the level and sends nothing to a server.
 */
@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
	@Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
	private void liteclient$hideFarEntities(Entity entity, Frustum frustum, double camX, double camY, double camZ, float partialTick, CallbackInfoReturnable<Boolean> cir) {
		if (LiteClientConfig.shouldHideEntity(entity, camX, camY, camZ)) {
			LiteClientConfig.countHidden();
			cir.setReturnValue(false);
		}
	}
}
