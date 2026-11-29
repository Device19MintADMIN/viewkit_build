package dev.viewkit.mixin;

import dev.viewkit.FreelookController;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @ModifyArgs(method = "setup",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"))
    private void viewkit$freelook(Args args) {
        if (FreelookController.isActive()) {
            args.set(0, FreelookController.yaw);
            args.set(1, FreelookController.pitch);
        }
    }
}
