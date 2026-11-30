package dev.viewkit;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;

public final class FreelookController {
    private static boolean active;
    private static boolean switchedPerspective;
    public static float yaw, pitch;

    public static void setActive(boolean a, Minecraft mc) {
        if (a && !active && mc.player != null) {
            yaw = mc.player.getYRot();
            pitch = mc.player.getXRot();
            // First person: show an orbiting third-person view while freelooking,
            // then restore first person afterwards.
            if (ViewKitConfig.I.freelookThirdPersonFromFirst
                    && mc.options.getCameraType() == CameraType.FIRST_PERSON) {
                mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                switchedPerspective = true;
            }
        }
        if (!a && active) {
            if (switchedPerspective && mc.options.getCameraType() == CameraType.THIRD_PERSON_BACK) {
                mc.options.setCameraType(CameraType.FIRST_PERSON);
            }
            switchedPerspective = false;
        }
        active = a;
    }

    public static boolean isActive() { return active; }

    public static void turn(double dYaw, double dPitch) {
        yaw += (float) dYaw * 0.15F;
        pitch = Math.max(-90F, Math.min(90F, pitch + (float) dPitch * 0.15F));
    }
}
