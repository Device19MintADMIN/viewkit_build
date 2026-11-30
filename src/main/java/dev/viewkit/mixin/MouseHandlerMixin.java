package dev.viewkit.mixin;

import dev.viewkit.ZoomController;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void viewkit$scroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
        if (ZoomController.isActive() && Minecraft.getInstance().gui.screen() == null && yOffset != 0) {
            ZoomController.scroll(yOffset);
            ci.cancel(); // don't change hotbar slot while zooming
        }
    }
}
