package dev.viewkit.mixin;

import dev.viewkit.FreelookController;
import dev.viewkit.ZoomController;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin {

    // 26.2: FOV moved from GameRenderer#getFov to Camera#calculateFov
    @Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true, require = 0)
    private void viewkit$zoom(CallbackInfoReturnable<Float> cir) {
        double f = ZoomController.factor();
        if (f > 1.0001) cir.setReturnValue((float) (cir.getReturnValueF() / f));
    }

    // 26.2: camera rotation hook moved from Camera#setup to Camera#alignWithEntity
    @ModifyArgs(method = "alignWithEntity",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation"),
            require = 0)
    private void viewkit$freelook(Args args) {
        if (FreelookController.isActive()) {
            args.set(0, FreelookController.yaw);
            args.set(1, FreelookController.pitch);
        }
    }
}
