package GameState;


public class Hex {
    public int row;
    public int col;
    public boolean isOccupied;


    public Hex(int row, int col) {
        if (row < 1 || row > 8 || col < 1 || col > 8) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        this.row = row;
        this.col = col;
        this.isOccupied = false;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public boolean isOccupied(){
        return isOccupied;
    }



    public boolean isAdjacent(Hex other){
        if (other == null) {
            return false; // ถ้า other เป็น null ให้ return false
        }

        int rowDiff = this.row - other.row;
        int colDiff = this.col - other.col;

        // กรณีตำแหน่งตรงกันจะไม่นับว่า adjacent
        if (rowDiff == 0 && colDiff == 0) {
            return false;
        }

        // ทิศทางที่ติดกันในระบบ Hex Grid (Offset-based)
        if (col % 2 == 0) { // อยู่แถวบน (up, upLeft, upRight) col == Even
            return (rowDiff == 1 && colDiff == 0) || // up
                    (rowDiff == 1 && colDiff == 1) || // upLeft (เฉพาะ even col)
                    (rowDiff == 1 && colDiff == -1) || // upRight (เฉพาะ even col)
                    (rowDiff == -1 && colDiff == 0) || // down (เฉพาะ even col)
                    (rowDiff == 0 && colDiff == 1) || // downLeft (เฉพาะ even col)
                    (rowDiff == 0 && colDiff == -1); // downRight (เฉพาะ even col)
        }
        else { // อยู่แถวบน (up, upLeft, upRight) col == Odd
            return  (rowDiff == 1 && colDiff == 0) || // up
                    (rowDiff == 0 && colDiff == 1) || // upLeft
                    (rowDiff == 0 && colDiff == -1) || // upRight
                    (rowDiff == -1 && colDiff == 0) || // down
                    (rowDiff == -1 && colDiff == 1) || // downLeft
                    (rowDiff == -1 && colDiff == -1); // downRight
        }
    }

    public boolean isEmpty(){
        return !isOccupied;
    }


}