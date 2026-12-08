package com.example.hideitems;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class HideItemsConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hideitems.properties");
    public static boolean hideItems = true;

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                for (String line : Files.readAllLines(FILE)) {
                    if (line.trim().startsWith("hideItems=")) {
                        hideItems = Boolean.parseBoolean(line.split("=", 2)[1].trim());
                    }
                }
            } else save();
        } catch (Exception ignored) {}
    }

    public static void save() {
        try {
            Files.writeString(FILE, "hideItems=" + hideItems + "\n");
        } catch (Exception ignored) {}
    }
}
