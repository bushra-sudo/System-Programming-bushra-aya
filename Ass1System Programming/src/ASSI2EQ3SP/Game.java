package ASSI2EQ3SP;
 

import java.util.ArrayList;
import java.util.List;

public abstract class Game {
    public static final int SIZE = 5;
    public static final int WIN_LENGTH = 4;

    private PlayerType[][] gameBoard = new PlayerType[SIZE][SIZE]; // null = empty cell
    private PlayerType turn = PlayerType.X;                        // X starts
    private PlayerType winner = null;
    private boolean gameOver = false;

    public PlayerType[][] getGameBoard() { return gameBoard; }
    public void setGameBoard(PlayerType[][] gameBoard) { this.gameBoard = gameBoard; }

    public synchronized PlayerType getTurn() { return turn; }
    public synchronized void setTurn(PlayerType turn) { this.turn = turn; }

    public synchronized PlayerType getWinner() { return winner; }
    public synchronized void setWinner(PlayerType winner) { this.winner = winner; }

    public synchronized boolean isGameOver() { return gameOver; }
    public synchronized void setGameOver(boolean gameOver) { this.gameOver = gameOver; }

    public synchronized void printBoard() {
        StringBuilder sb = new StringBuilder("\n    1 2 3 4 5\n");
        for (int i = 0; i < SIZE; i++) {
            sb.append(i + 1).append("   ");
            for (int j = 0; j < SIZE; j++) {
                sb.append(gameBoard[i][j] == null ? "." : gameBoard[i][j]).append(' ');
            }
            sb.append('\n');
        }
        System.out.println(sb);
    }

    public synchronized List<Cell> getFreeCells() {
        List<Cell> free = new ArrayList<>();
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (gameBoard[i][j] == null) free.add(new Cell(i, j));
        return free;
    }

    public synchronized boolean isBoardFull() {
        return getFreeCells().isEmpty();
    }

    /**
     * Tries to place a mark. Succeeds only if the game is on, it is the player's
     * turn and the cell is valid and empty. Prints the board, checks for a win
     * and passes the turn.
     */
    public synchronized boolean makeMove(PlayerType type, int row, int col) {
        if (gameOver || turn != type) return false;
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return false;
        if (gameBoard[row][col] != null) return false;

        gameBoard[row][col] = type;
        System.out.println("Player " + type + " played (" + (row + 1) + "," + (col + 1) + ")");
        printBoard();

        if (checkWin(row, col, type)) {
            winner = type;
            gameOver = true;
        } else {
            turn = type.other();
        }
        return true;
    }

    // Looks for 4 identical marks in a row through the last placed cell
    private boolean checkWin(int row, int col, PlayerType type) {
        int[][] dirs = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int[] d : dirs) {
            int count = 1 + count(row, col, d[0], d[1], type) + count(row, col, -d[0], -d[1], type);
            if (count >= WIN_LENGTH) return true;
        }
        return false;
    }

    private int count(int r, int c, int dr, int dc, PlayerType type) {
        int n = 0;
        r += dr;
        c += dc;
        while (r >= 0 && r < SIZE && c >= 0 && c < SIZE && gameBoard[r][c] == type) {
            n++;
            r += dr;
            c += dc;
        }
        return n;
    }

    /** Creates the two players (version specific). */
    protected abstract Player[] createPlayers();

    /** Runs the game: starts both threads and waits until they finish. */
    public void play() {
        Player[] players = createPlayers();
        printBoard();
        for (Player p : players) p.start();
        for (Player p : players) {
            try {
                p.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        if (getWinner() != null) System.out.println("Player " + getWinner() + " wins!");
        else System.out.println("It's a draw!");
    }
}