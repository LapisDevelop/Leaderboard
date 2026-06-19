package lapisdev.com.lapisLeaderboard.general;

import lapisdev.com.lapisLeaderboard.leave.LeaveEvent;
import org.bukkit.event.Listener;

public class EventRegistry {
    public static void handle(Listener listener){
        LapisLeaderboard.plugin.getServer().getPluginManager().registerEvents(listener, LapisLeaderboard.plugin);
    }

    public static void register(){
        handle(new LeaveEvent());
    }
}