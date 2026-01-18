package assignment2;

public class Board {
    private int size;
    private Doll[][] grid;
    private Player player1;
    private Player player2;

    public Board(int size, Player player1, Player player2) {
        this.size = size;
        this.player1 = player1;
        this.player2 = player2;
        grid = new Doll[size][size];
        initializeBoard();
    }

    private void initializeBoard() {
    for (int row = 0; row < 2; row++) {
        for (int col = 0; col < size; col++) {
            grid[row][col] = new Doll(player1, row, col);
        }
    }

    for (int row = size - 2; row < size; row++) {
        for (int col = 0; col < size; col++) {
            grid[row][col] = new Doll(player2, row, col);
        }
    }
}


    public int getSize() {
        return size;
    }

    public boolean isMoveValid(Player player, int fromRow, int fromCol, int toRow, int toCol) {
        if (isWithinBounds(toRow, toCol)) {
            Doll fromDoll = grid[fromRow][fromCol];
            Doll toDoll = grid[toRow][toCol];

            if (fromDoll != null && fromDoll.getPlayer() == player) {
                if (toDoll == null) {
                    return (toRow == fromRow + (player.isPlayerOne() ? 1 : -1) && Math.abs(toCol - fromCol) <= 1);
                } else if (toDoll.getPlayer() != player) {
                    return (Math.abs(toCol - fromCol) == 1 && toRow == fromRow + (player.isPlayerOne() ? 1 : -1));
                }
            }
        }
        return false;
    }

    private boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    public void moveDoll(int fromRow, int fromCol, int toRow, int toCol) {
        Doll movingDoll = grid[fromRow][fromCol];
        grid[toRow][toCol] = movingDoll;
        grid[fromRow][fromCol] = null;
        movingDoll.setPosition(toRow, toCol);
    }

    public boolean checkWinCondition(Player player) {
        int winRow = player.isPlayerOne() ? size - 1 : 0;
        for (int col = 0; col < size; col++) {
            if (grid[winRow][col] != null && grid[winRow][col].getPlayer() == player) {
                return true;
            }
        }
        return false;
    }

    public void reset() {
    for (int row = 0; row < size; row++) {
        for (int col = 0; col < size; col++) {
            grid[row][col] = null; 
        }
    }
    initializeBoard(); 
}


    public Doll getDollAt(int row, int col) {
        return grid[row][col];
    }
}
