package lapisdev.com.lapisLeaderboard.general;

import com.mojang.brigadier.arguments.StringArgumentType;
import io.papermc.paper.command.brigadier.Commands;
import lapisdev.com.lapisLeaderboard.message.LeaderboardCmd;

public class CommandRegistry {
    public static void register(Commands r){
        r.register(Commands.literal("leaderboard")
                .then(Commands.argument("material", StringArgumentType.string())
                        .executes(LeaderboardCmd::execute))
                .build());
    }
}
