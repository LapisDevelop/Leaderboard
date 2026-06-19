package lapisdev.com.lapisLeaderboard.message;

import java.util.Comparator;

public class Sorter implements Comparator<PlayerClass> {
    @Override
    public int compare(PlayerClass object1, PlayerClass object2){
        return object1.count - object2.count;
    }
}
