package entities;

import java.util.Random;

import interfaces.IPlayer;

public class BotPlayer implements IPlayer {
    private String name;
    private int score = 0;

    public void setName() {
        this.name = "BotPlayer";
    }

    public String getName() {
        return this.name;
    }

    public int sendMove(int moves) {
        return new Random().nextInt(moves);
    }

    @Override
    public void addScore() {
        this.score++;
    }

    @Override
    public int getScore() {
        return this.score;
    }
}
