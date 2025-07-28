package interfaces;

public interface IPlayer {
    void setName();

    String getName();

    int sendMove(int moves);

    void addScore();

    int getScore();
}