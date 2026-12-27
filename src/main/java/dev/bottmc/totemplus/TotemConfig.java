package dev.bottmc.totemplus;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TotemConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("bott-totem-plus.json");
    public static boolean hudEnabled = true;
    public static boolean showInventoryCount = true;
    public static boolean showPopCounter = true;
    public static boolean flashEnabled = true;
    public static boolean compactHud = false;
    public static int hudX = 8, hudY = 8;
    public static int hudColor = 0xFF50DDE5;

    private TotemConfig() { }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    Snapshot saved = GSON.fromJson(reader, Snapshot.class);
                    if (saved != null) apply(saved);
                }
            } else save();
        } catch (Exception e) {
            System.err.println("[BOTT TOTEM+] Could not load config: " + e.getMessage());
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) { GSON.toJson(new Snapshot(), writer); }
        } catch (Exception e) {
            System.err.println("[BOTT TOTEM+] Could not save config: " + e.getMessage());
        }
    }

    private static void apply(Snapshot c) {
        hudEnabled = c.hudEnabled;
        showInventoryCount = c.showInventoryCount;
        showPopCounter = c.showPopCounter;
        flashEnabled = c.flashEnabled;
        compactHud = c.compactHud;
        hudX = Math.max(0, c.hudX);
        hudY = Math.max(0, c.hudY);
        hudColor = c.hudColor;
    }

    private static final class Snapshot {
        boolean hudEnabled = TotemConfig.hudEnabled;
        boolean showInventoryCount = TotemConfig.showInventoryCount;
        boolean showPopCounter = TotemConfig.showPopCounter;
        boolean flashEnabled = TotemConfig.flashEnabled;
        boolean compactHud = TotemConfig.compactHud;
        int hudX = TotemConfig.hudX, hudY = TotemConfig.hudY;
        int hudColor = TotemConfig.hudColor;
    }
}
