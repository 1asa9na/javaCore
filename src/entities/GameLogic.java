package entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

import interfaces.ILogic;
import interfaces.IPlayer;

public class GameLogic implements ILogic {
    private final GameField gameField;
    private final String[] moves = {"Rock", "Paper", "Scissors"};

    public GameLogic(GameField gameField) {
        this.gameField = gameField;
    }

    private void initializePlayers() {
        for (IPlayer player : gameField.getPlayers()) {
            player.setName();
        }
        System.out.println("Game started with players: " + gameField.getPlayers().stream().map(IPlayer::getName).collect(Collectors.toList()));
    }

    private void initializeMoves() {
        System.out.println("Available moves:");
        for (int i = 0; i < moves.length; i++) {
            System.out.println((i + 1) + ". "+ moves[i]);
        }
    }
    
    @Override
    public void startGame() {
        initializePlayers();
        initializeMoves();
    }

    @Override
    public void determineWinners() {
        ArrayList<IPlayer> players = gameField.getPlayers();
        players.sort((p1, p2) -> Integer.compare(p2.getScore(), p1.getScore()));
        System.out.println("Winners determined:");
        for (IPlayer player : players) {
            System.out.println(player.getName() + ": " + player.getScore() + " points");
        }
    }

    @Override
    public void processMoves() {
        final HashMap<IPlayer, Integer> playerMoves = gameField.getPlayersMoves();
        for(int i = 0; i < gameField.getPlayers().size(); i++) {
            for(int j = i + 1; j < gameField.getPlayers().size(); j++) {
                IPlayer player1 = gameField.getPlayers().get(i);
                IPlayer player2 = gameField.getPlayers().get(j);
                
                int move1 = playerMoves.get(player1);
                int move2 = playerMoves.get(player2);

                System.out.println(player1.getName() + " chose: " + moves[move1]);
                System.out.println(player2.getName() + " chose: " + moves[move2]);
                
                if (move1 == move2) {
                    System.out.println("It's a tie!");
                } else if ((move1 + 1) % 3 == move2) {
                    System.out.println(player2.getName() + " wins against " + player1.getName());
                    player2.addScore();
                } else {
                    System.out.println(player1.getName() + " wins against " + player2.getName());
                    player1.addScore();
                }
            }
        }
    }
}