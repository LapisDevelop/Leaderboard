package lapisdev.com.lapisLeaderboard.message;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import lapisdev.com.lapisLeaderboard.general.Data;
import net.kyori.adventure.text.Component;

public class LeaderboardCmd {
    public static int execute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        String material = ctx.getArgument("material", String.class);
        if (material.equalsIgnoreCase("diamond")){
            ctx.getSource().getSender().sendMessage(CreateMessage.getMessage(Data.playerDiamonds, "diamonds"));
            return 1;
        }

        else if (material.equalsIgnoreCase("netherite")){
            ctx.getSource().getSender().sendMessage(CreateMessage.getMessage(Data.playerNetherite, "netherite"));
            return 1;
        }
        else {
            ctx.getSource().getSender().sendMessage(Component.text("There is no leaderboard for that item"));
            return 0;
        }
    }
}
