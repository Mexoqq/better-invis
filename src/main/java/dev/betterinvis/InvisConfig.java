package dev.betterinvis;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class InvisConfig {
    public boolean showMyself = true;     // faint ghost of you when you are invisible
    public int opacity = 35;              // ghost opacity in percent (vanilla is 15)
    public int layerOpacity = 70;         // opacity of hat / jacket / sleeves / pants on the ghost
    public boolean showOthers = true;     // faint ghost of other invisible players
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("betterinvis.json");
    public static InvisConfig INSTANCE = new InvisConfig();

    public static void load() {
        try {
            if (Files.exists(FILE)) { InvisConfig c = GSON.fromJson(Files.readString(FILE), InvisConfig.class); if (c != null) INSTANCE = c; }
            else save();
        } catch (Exception e) { e.printStackTrace(); }
    }
    public static void save() { try { Files.writeString(FILE, GSON.toJson(INSTANCE)); } catch (Exception e) { e.printStackTrace(); } }
}
