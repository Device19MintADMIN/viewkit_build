package dev.viewkit;

public final class ZoomController {
    private static boolean active;
    private static double divisor = -1;
    private static double current = 1.0;
    private static long last = System.nanoTime();

    private static double divisor() {
        if (divisor < 0) divisor = ViewKitConfig.I.zoomDivisor;
        return divisor;
    }

    public static void setActive(boolean a) {
        // New zoom starts at the default level unless "rememberLastZoom" is on.
        if (a && !active && !ViewKitConfig.I.rememberLastZoom) divisor = ViewKitConfig.I.zoomDivisor;
        active = a;
    }

    public static boolean isActive() { return active; }

    public static void scroll(double notches) {
        ViewKitConfig c = ViewKitConfig.I;
        double d = divisor() * Math.pow(1.0 + c.scrollStep, notches);
        divisor = Math.max(c.zoomMin, Math.min(c.zoomMax, d));
    }

    /** Smoothed zoom factor; 1.0 = no zoom. Called once per frame from the FOV mixin. */
    public static double factor() {
        long now = System.nanoTime();
        double dt = Math.min(0.1, (now - last) / 1e9);
        last = now;
        double target = active ? divisor() : 1.0;
        current += (target - current) * (1.0 - Math.exp(-dt * ViewKitConfig.I.smoothSpeed));
        if (Math.abs(current - target) < 0.001) current = target;
        return current;
    }

    public static double sensitivityScale() {
        return ViewKitConfig.I.scaleSensitivity && current > 1.0 ? 1.0 / current : 1.0;
    }
}
