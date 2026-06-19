package lapisdev.com.lapisLeaderboard.message;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;

import net.kyori.adventure.text.Component;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class CreateMessage {
    public static Component getMessage(HashMap<UUID, Integer> map, String material){
        Component message = Component.empty();

        ArrayList<PlayerClass> playerDiamondList = new ArrayList<>();
        for (UUID uuid : map.keySet()){
            int count = map.get(uuid);
            playerDiamondList.add(new PlayerClass(uuid, count));
        }

        playerDiamondList.sort(new Sorter());
        playerDiamondList = new ArrayList<>(playerDiamondList.reversed());

        for (int i = 0; i < Math.min(playerDiamondList.size(), 10); i++){
            UUID uuid = playerDiamondList.get(i).uuid;
            int count = playerDiamondList.get(i).count;
            String name = Bukkit.getOfflinePlayer(uuid).getName();
            String tempMsg = (i + 1) + "- " + name + " has " + count + material + "\n";
            message = message.append(MiniMessage.miniMessage().deserialize(tempMsg));
        }

        return message;
    }
}
