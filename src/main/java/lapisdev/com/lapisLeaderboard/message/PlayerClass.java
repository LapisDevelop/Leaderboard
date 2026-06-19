package lapisdev.com.lapisLeaderboard.message;

import java.util.UUID;

public class PlayerClass {
    public UUID uuid;
    public int count;

    public PlayerClass(UUID uuid, int count){
        this.uuid = uuid;
        this.count = count;
    }
}
