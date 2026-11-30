package dev.viewkit;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class ViewKitClient implements ClientModInitializer {
    public static KeyMapping ZOOM, FREELOOK;
    private static boolean freelookToggled;
    private static boolean sneakWanted;

    @Override
    public void onInitializeClient() {
        ViewKitConfig.load();
        KeyMapping.Category cat = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("viewkit", "main"));
        ZOOM = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.viewkit.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, cat));
        FREELOOK = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.viewkit.freelook", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, cat));
        ClientTickEvents.END_CLIENT_TICK.register(ViewKitClient::tick);
    }

    private static void tick(Minecraft mc) {
        boolean inWorld = mc.player != null && mc.gui.screen() == null;

        ZoomController.setActive(inWorld && ZOOM.isDown());

        boolean want;
        if (ViewKitConfig.I.freelookToggle) {
            while (FREELOOK.consumeClick()) freelookToggled = !freelookToggled;
            if (!inWorld) freelookToggled = false;
            want = freelookToggled;
        } else {
            want = FREELOOK.isDown();
        }
        FreelookController.setActive(inWorld && want, mc.player);

        // Keep toggled sneak alive through inventories/menus (old pre-1.21.9 behaviour).
        if (mc.player != null && ViewKitConfig.I.keepSneakInGuis && mc.options.toggleCrouch().get()) {
            KeyMapping shift = mc.options.keyShift;
            if (mc.gui.screen() == null) {
                sneakWanted = shift.isDown();
            } else if (sneakWanted && !shift.isDown()) {
                shift.setDown(true); // toggle-type key: flips back on
            }
        } else if (mc.player == null) {
            sneakWanted = false;
        }
    }
}
