package GameState;


import java.util.LinkedList;

public class GameState implements GameStateInterface {
    public Board board;

    public int turnCount = 0;
    public boolean gameOver = false;
    public GameMode gameMode;

    public long maxTurns;

    public GameState(Player player1, Player player2, Board board, GameMode gameMode) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = board;
        this.gameMode = gameMode;
        this.currentPlayer = player1;

    }

    @Override
    public void updateToNextTurn() {
        if (gameOver) return;
        turnCount++;

        if (turnCount >= maxTurns) {
            setGameOver();
        }



    }

    public LinkedList<String> processCurrentTurn() {
        LinkedList<String> log = new LinkedList<>();
     return log;

    }

    @Override
    public GameState getCurrentState() {
        return this;
    }

    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    @Override
    public void setGameOver() {
        this.gameOver = true;
    }

    @Override
    public void setGameMode(GameMode mode) {
        this.gameMode = mode;
    }

    @Override
    public GameMode getGameMode() {
        return this.gameMode;
    }

    public Board getBoard() {
        return board;
    }


    public boolean validateMove(Hex from, Hex to){
        if (from == null || to == null) return false;
        if (from == to) return false;
        if (!from.isAdjacent(to)) return false;
        if (!to.isEmpty()) return false;



        return true;
    }


}