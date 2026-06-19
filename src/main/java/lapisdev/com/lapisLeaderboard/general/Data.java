package lapisdev.com.lapisLeaderboard.general;

import org.bukkit.Material;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class Data {
    public static HashMap<UUID, Integer> playerDiamonds = new HashMap<>();
    public static HashMap<UUID, Integer> playerNetherite = new HashMap<>();

    public static List<String> fileList = new ArrayList<>() {{
        add("diamond-leaderboard.yml");
        add("netherite-leaderboard.yml");
    }};

    public static HashMap<Material, Integer> diamondItems = new HashMap<>(){{
        put(Material.DIAMOND, 1);
        put(Material.DIAMOND_BLOCK, 9);
    }};
    public static HashMap<Material, Integer> netheriteItems = new HashMap<>() {{
        put(Material.NETHERITE_INGOT, 1);
        put(Material.NETHERITE_BLOCK, 9);
    }};
}
