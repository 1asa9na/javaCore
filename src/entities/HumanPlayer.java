package entities;

import java.util.Random;
import java.util.Scanner;
import interfaces.IPlayer;

public class HumanPlayer implements IPlayer {
    private String name;
    private final Scanner sc = new Scanner(System.in);
    private int score = 0;

    @Override
    public void setName() {
        try {
            System.out.print("Enter your name: ");
            this.name = sc.nextLine();
        } catch (Exception e) {
            this.name = "HumanPlayer";
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int sendMove(int moves) {
        int move;
        try {
            move = sc.nextInt() - 1;
        } catch (Exception e) {
            move = new Random().nextInt(moves);
        }
        return move;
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