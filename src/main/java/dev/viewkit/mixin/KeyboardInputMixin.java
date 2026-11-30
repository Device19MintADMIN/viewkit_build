package dev.viewkit.mixin;

import dev.viewkit.ViewKitClient;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {
    // Keeps the sneak input on (also sent to the server) while a menu is open.
    @Inject(method = "tick", at = @At("RETURN"), require = 0)
    private void viewkit$keepSneak(CallbackInfo ci) {
        if (ViewKitClient.forceSneak) {
            Input p = this.keyPresses;
            this.keyPresses = new Input(p.forward(), p.backward(), p.left(), p.right(), p.jump(), true, p.sprint());
        }
    }
}
