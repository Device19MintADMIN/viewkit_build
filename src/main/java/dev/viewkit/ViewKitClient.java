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
        boolean screenOpen = mc.gui.screen() != null;
        boolean inWorld = mc.player != null && !screenOpen;

        ZoomController.setActive(inWorld && ZOOM.isDown());

        boolean want;
        if (ViewKitConfig.I.freelookToggle) {
            while (FREELOOK.consumeClick()) freelookToggled = !freelookToggled;
            if (!inWorld) freelookToggled = false;
            want = freelookToggled;
        } else {
            want = FREELOOK.isDown();
        }
        FreelookController.setActive(inWorld && want, mc);
    }
}
