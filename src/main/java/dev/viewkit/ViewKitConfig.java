package dev.viewkit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Plain JSON config: .minecraft/config/viewkit.json */
public final class ViewKitConfig {
    private static final int VERSION = 2;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("viewkit.json");
    public static ViewKitConfig I = new ViewKitConfig();

    public int configVersion = VERSION;

    // Zoom
    public double zoomDivisor = 2.5;       // zoom level at the start of every hold
    public double zoomMin = 1.2;
    public double zoomMax = 100.0;
    public double scrollStep = 0.2;        // 20% per scroll notch
    public double smoothSpeed = 14.0;      // higher = snappier
    public boolean scaleSensitivity = true;
    public boolean rememberLastZoom = false; // true = keep scrolled level for next use
    // Freelook
    public boolean freelookToggle = false;           // false = hold key
    public boolean freelookThirdPersonFromFirst = true; // first person -> orbit camera while freelooking
    // Sneak
    public boolean keepSneakInGuis = true;

    public static void load() {
        try {
            ViewKitConfig loaded = null;
            if (Files.exists(FILE)) loaded = GSON.fromJson(Files.readString(FILE), ViewKitConfig.class);
            // Old config versions get reset so the new defaults apply.
            I = (loaded == null || loaded.configVersion < VERSION) ? new ViewKitConfig() : loaded;
            Files.writeString(FILE, GSON.toJson(I));
        } catch (Exception e) {
            e.printStackTrace();
            I = new ViewKitConfig();
        }
    }
}
