package lapisdev.com.lapisLeaderboard.general;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;

public final class LapisLeaderboard extends JavaPlugin {
    public static LapisLeaderboard plugin;

    @Override
    public void onEnable() {
        LapisLeaderboard.plugin = this;
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, registry -> CommandRegistry.register(registry.registrar()));
        EventRegistry.register();

        LeaderboardFile.load("diamond-leaderboard.yml", Data.playerDiamonds);
        LeaderboardFile.load("netherite-leaderboard.yml", Data.playerNetherite);
    }

    @Override
    public void onDisable() {
        try {
            LeaderboardFile.save("diamond-leaderboard.yml", Data.playerDiamonds);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            LeaderboardFile.save("netherite-leaderboard.yml", Data.playerNetherite);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
