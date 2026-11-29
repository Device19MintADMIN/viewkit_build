package dev.viewkit.mixin;

import dev.viewkit.FreelookController;
import dev.viewkit.ZoomController;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    // Freelook: mouse movement rotates the camera instead of the player.
    @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
    private void viewkit$freelook(double yRot, double xRot, CallbackInfo ci) {
        if ((Object) this instanceof LocalPlayer && FreelookController.isActive()) {
            FreelookController.turn(yRot, xRot);
            ci.cancel();
        }
    }

    // Zoom: scale mouse sensitivity with zoom level.
    @ModifyVariable(method = "turn", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private double viewkit$scaleYaw(double v) {
        return (Object) this instanceof LocalPlayer ? v * ZoomController.sensitivityScale() : v;
    }

    @ModifyVariable(method = "turn", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private double viewkit$scalePitch(double v) {
        return (Object) this instanceof LocalPlayer ? v * ZoomController.sensitivityScale() : v;
    }
}
