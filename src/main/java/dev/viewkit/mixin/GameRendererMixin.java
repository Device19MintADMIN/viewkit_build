package dev.viewkit.mixin;

import dev.viewkit.ZoomController;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void viewkit$zoom(Camera camera, float partialTicks, boolean useConfiguredFov,
                              CallbackInfoReturnable<Float> cir) {
        if (!useConfiguredFov) return; // leave hand FOV alone
        double f = ZoomController.factor();
        if (f > 1.0001) cir.setReturnValue((float) (cir.getReturnValueF() / f));
    }
}
