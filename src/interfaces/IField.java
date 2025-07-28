package interfaces;

import java.util.ArrayList;
import java.util.HashMap;

public interface IField {
    void addPlayer(IPlayer player);

    ArrayList<IPlayer> getPlayers();
    
    HashMap<IPlayer, Integer> getPlayersMoves();
}
