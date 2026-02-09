package GameState;

public class Board {
    private final int size = 9;
    public Hex[][] grid;

    public Board() {
        grid = new Hex[size][size];
        for (int row = 1; row < size; row++) {
            for (int col = 1; col < size; col++) {
                grid[row][col] = new Hex(row, col);
            }
        }
    }
}