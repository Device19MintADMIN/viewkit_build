package dev.viewkit;

import net.minecraft.client.player.LocalPlayer;

public final class FreelookController {
    private static boolean active;
    public static float yaw, pitch;

    public static void setActive(boolean a, LocalPlayer p) {
        if (a && !active && p != null) { yaw = p.getYRot(); pitch = p.getXRot(); }
        active = a;
    }

    public static boolean isActive() { return active; }

    public static void turn(double dYaw, double dPitch) {
        yaw += (float) dYaw * 0.15F;
        pitch = Math.max(-90F, Math.min(90F, pitch + (float) dPitch * 0.15F));
    }
}
