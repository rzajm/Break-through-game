package assignment2;

public class Game {
    private Player player1;
    private Player player2;
    private Board board;
    private Player currentPlayer;
    private GamePlayWindow gamePlayWindow;

    public Game(int boardSize) {
        player1 = new Player("Player 1", true);
        player2 = new Player("Player 2", false);
        board = new Board(boardSize, player1, player2);
        currentPlayer = player1;
    }

    public void startGame() {
        gamePlayWindow = new GamePlayWindow(board.getSize(), this);
        gamePlayWindow.display();
    }

    public void handleMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (board.isMoveValid(currentPlayer, fromRow, fromCol, toRow, toCol)) {
            board.moveDoll(fromRow, fromCol, toRow, toCol);
            gamePlayWindow.updateBoard();

            if (board.checkWinCondition(currentPlayer)) {
                gamePlayWindow.showWinner(currentPlayer.getName());
                resetGame();
            } else {
                switchTurns();
            }
        }
    }

    private void switchTurns() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        gamePlayWindow.updateTurnIndicator(currentPlayer.getName());
    }

   private void resetGame() {
    board.reset(); 
    currentPlayer = player1; 
    gamePlayWindow.updateBoard(); 
}


    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Board getBoard() {
        return board;
    }
}
