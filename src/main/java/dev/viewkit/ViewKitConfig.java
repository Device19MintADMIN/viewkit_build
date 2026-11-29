package dev.viewkit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Plain JSON config: .minecraft/config/viewkit.json (no config library needed). */
public final class ViewKitConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("viewkit.json");
    public static ViewKitConfig I = new ViewKitConfig();

    // Zoom
    public double zoomDivisor = 4.0;      // starting zoom level
    public double zoomMin = 1.5;
    public double zoomMax = 30.0;
    public double scrollStep = 0.15;      // 15% per scroll notch
    public double smoothSpeed = 14.0;     // higher = snappier
    public boolean scaleSensitivity = true;
    // Freelook
    public boolean freelookToggle = false; // false = hold key
    // Sneak
    public boolean keepSneakInGuis = true;

    public static void load() {
        try {
            if (Files.exists(FILE)) I = GSON.fromJson(Files.readString(FILE), ViewKitConfig.class);
            if (I == null) I = new ViewKitConfig();
            Files.writeString(FILE, GSON.toJson(I)); // rewrite so new options appear
        } catch (Exception e) {
            e.printStackTrace();
            I = new ViewKitConfig();
        }
    }
}
