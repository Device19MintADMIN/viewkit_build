package dev.viewkit.mixin;

import dev.viewkit.ViewKitConfig;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps toggled sneak active while menus are open.
 * Everything happens inside the same input tick that vanilla uses, so there is no
 * one-tick gap (that gap was the "burst" when opening/closing a menu).
 */
@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {
    @org.spongepowered.asm.mixin.Unique private static boolean viewkit$wanted;
    @org.spongepowered.asm.mixin.Unique private static boolean viewkit$wasScreen;

    @Inject(method = "tick", at = @At("RETURN"), require = 0)
    private void viewkit$keepSneak(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        boolean screen = mc.gui.screen() != null;

        if (!ViewKitConfig.I.keepSneakInGuis || !mc.options.toggleCrouch().get()) {
            viewkit$wanted = false;
            viewkit$wasScreen = screen;
            return;
        }

        KeyMapping shift = mc.options.keyShift;
        Input p = this.keyPresses;
        boolean force = false;

        if (screen) {
            force = viewkit$wanted;                      // menu open: keep sneaking
        } else {
            if (viewkit$wasScreen && viewkit$wanted && !shift.isDown()) {
                shift.setDown(true);                     // menu just closed: toggle back ON once
                force = true;                            // and don't lose this tick
            } else {
                viewkit$wanted = p.shift();              // normal play: remember sneak state
            }
        }
        viewkit$wasScreen = screen;

        if (force && !p.shift()) {
            this.keyPresses = new Input(p.forward(), p.backward(), p.left(), p.right(), p.jump(), true, p.sprint());
        }
    }
}
