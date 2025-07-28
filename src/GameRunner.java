import entities.BotPlayer;
import entities.GameField;
import entities.GameLogic;
import entities.HumanPlayer;

public class GameRunner {
    public static void main(String[] args) throws Exception {
        GameField gameField = new GameField();
        gameField.addPlayer(new HumanPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());
        gameField.addPlayer(new BotPlayer());

        GameLogic gameLogic = new GameLogic(gameField);
        gameLogic.startGame();
        gameLogic.processMoves();
        gameLogic.determineWinners();
    }
}