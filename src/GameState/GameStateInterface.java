package GameState;

public interface GameStateInterface {
    void updateToNextTurn();
    GameState getCurrentState();
    boolean isGameOver();
    void setGameOver();
    void setGameMode(GameMode mode);
    GameMode getGameMode();
}