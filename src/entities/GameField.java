package entities;

import java.util.ArrayList;
import java.util.HashMap;

import interfaces.IField;
import interfaces.IPlayer;

public class GameField implements IField {
    final ArrayList<IPlayer> players;

    public GameField() {
        this.players = new ArrayList<>();
    }

    @Override
    public void addPlayer(IPlayer player) {
        players.add(player);
    }

    @Override
    public ArrayList<IPlayer> getPlayers() {
        return players;
    }

    @Override
    public HashMap<IPlayer, Integer> getPlayersMoves() {
        HashMap<IPlayer, Integer> moves = new HashMap<>();
        for (IPlayer player : players) {
            moves.put(player, player.sendMove(3));
        }
        return moves;
    }
}
