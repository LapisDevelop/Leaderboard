package lapisdev.com.lapisLeaderboard.general;

import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

public class LeaderboardFile {
    public static void load(String file, HashMap<UUID, Integer> map){
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(new File(LapisLeaderboard.plugin.getDataFolder(), file));
        for (String uuidString : yaml.getKeys(false)){
            UUID uuid = UUID.fromString(uuidString);
            int count = yaml.getInt(uuidString);
            map.put(uuid, count);
        }
    }

    public static void save(String file, HashMap<UUID, Integer> map) throws IOException {
        YamlConfiguration yaml = new YamlConfiguration();
        for (UUID uuid : map.keySet()){
            yaml.set(uuid.toString(), map.get(uuid));
        }
        yaml.save(new File(LapisLeaderboard.plugin.getDataFolder(), file));
    }
}