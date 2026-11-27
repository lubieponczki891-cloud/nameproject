package pl.nameproject;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class NameConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nameproject.json");

    public static NameConfig INSTANCE = new NameConfig();

    public boolean enabled = false;
    public String name = "";

    /** true = następna wiadomość z czatu zostanie przechwycona jako nowa nazwa */
    public transient boolean awaitingChat = false;

    public static boolean isValid(String s) {
        return s != null && s.matches("[A-Za-z0-9]{3,15}");
    }

    public boolean isActive() {
        return enabled && isValid(name);
    }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                try (Reader r = Files.newBufferedReader(FILE)) {
                    NameConfig c = GSON.fromJson(r, NameConfig.class);
                    if (c != null) INSTANCE = c;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            GSON.toJson(INSTANCE, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
