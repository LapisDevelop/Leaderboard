package lapisdev.com.lapisLeaderboard.leave;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.block.ShulkerBox;

import java.util.HashMap;

public class LeaveSave {
    public static int InventoryCheck(HashMap<Material, Integer> map, Player player, Inventory inventory) {
        int count = 0;
        for (ItemStack item : inventory.getContents()) {
            if (item == null) {continue;}
            for (Material material : map.keySet()) {
                if (item.getType().equals(material)) {
                    count += item.getAmount() * map.get(material);
                }
            }

            if (item.getItemMeta() instanceof BlockStateMeta meta && meta.getBlockState() instanceof ShulkerBox shulker) {
                count += InventoryCheck(map, player, shulker.getInventory());
            }
        }
        return count;
    }
}