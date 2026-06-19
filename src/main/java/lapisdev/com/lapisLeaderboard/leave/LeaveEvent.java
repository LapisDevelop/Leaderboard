package lapisdev.com.lapisLeaderboard.leave;


import lapisdev.com.lapisLeaderboard.general.Data;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;

public class LeaveEvent implements Listener {
    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event){
        Player player = event.getPlayer();
        Inventory inventory = player.getInventory();
        Inventory enderChest = player.getEnderChest();

        int diamondCount = 0;
        diamondCount += LeaveSave.InventoryCheck(Data.diamondItems, player, inventory);
        diamondCount += LeaveSave.InventoryCheck(Data.diamondItems, player, enderChest);
        Data.playerDiamonds.put(player.getUniqueId(), diamondCount);

        int netheriteCount = 0;
        netheriteCount += LeaveSave.InventoryCheck(Data.netheriteItems, player, inventory);
        netheriteCount += LeaveSave.InventoryCheck(Data.netheriteItems, player, enderChest);
        Data.playerNetherite.put(player.getUniqueId(), netheriteCount);
    }
}
