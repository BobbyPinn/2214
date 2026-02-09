import itsc2214.LightsOff;
import java.util.Scanner;
import java.util.Random;

/**
 * This class handles the logic of the lightsOff game.
 * 
 * @author Jesus Pichardo
 * @version Feb 7 2026
 */
public class Project1 implements LightsOff {
    private int numWins;
    private int size;
    private int numMoves;
    private boolean[][] board;

    // Define 3 constructors
    /**
     * no argument constructor, calls the no argumant initializer.
     */
    public Project1() {
        numWins = 0;
        initialize();
    }

    /**
     * Creates a new lightsOff game using a predefined baord index.
     * 
     * @param boardIndex an index used to access the boards list of predefined board
     *                   configurations
     */
    public Project1(int boardIndex) {
        numWins = 0;
        initialize(boardIndex);
    }

    /**
     * Creates a new lightsOff game using a string representation of a game board.
     * 
     * @param boardStr string representation of the game board
     */
    public Project1(String boardStr) {
        numWins = 0;
        initialize(boardStr);
    }

    /**
     * This method returns the number of games you have won since this instance was
     * created. The count of wins is stored in an instance variable, initialized it
     * in the constructor to 0, and incremented inside of the play() method when a
     * game is over..
     *
     * @return number of wins
     */
    public int numWins() {
        return numWins;
    }

    @Override
    /**
     * Returns the size of the board. The board is always
     * a square of size.
     *
     * @return size of the board
     */
    public int size() {
        return size;
    }

    /**
     * Initialized the game using one of the boards
     * defined in the LightsOff interface. Select
     * a random number between 0 and boards.length
     * and call initialize(boards[index selected])
     */
    public void initialize() {
        Random r = new Random();
        int idx = r.nextInt(boards.length); // generate a random int
        initialize(boards[idx]);
    }

    /**
     * Initialize the game based on the index of one
     * of the boards in the LightsOff interface.
     * This method can in effect simply redirect the
     * call to <code>initialize(boards[boardIndex])</code>.
     * If the index is not valid, it should use 0.
     *
     * @param boardIndex a value between 0 and <code>boards.length</code>
     */
    public void initialize(int boardIndex) {
        if (boardIndex < 0 || boardIndex >= boards.length) {
            initialize(boards[0]);
        } else {
            initialize(boards[boardIndex]);
        }
    }

    /**
     * Initialize a board using a string representation of a
     * game board. The format of the string is defined in the
     * project specifications. You must use a scanner to parse
     * the line. The size of the board will be the number of "|"
     * characters in the boardStr. This routine also should
     * initialize number of moves to 0.
     * 
     * @param boardStr string representation of the game board
     */
    public void initialize(String boardStr) {
        // First, count number of lines in the board by counting
        // number of | in the string and store it size.
        int count = 0;
        for (int i = 0; i < boardStr.length(); i++) {
            char c = boardStr.charAt(i);
            if (c == '|') {
                count++;
            }
        }

        // Then allocate a boolean 2d array of the appropriate size
        // and initialize numMoves to 0

        board = new boolean[count][count];
        size = count;
        numMoves = 0;

        // Now, parse the boardStr using a scanner and
        // store the appropriate true/false in each position
        // in the array.

        int row = 0;
        int col = 0;
        Scanner tokenScanner = new Scanner(boardStr);
        while (tokenScanner.hasNext()) {

            String token = tokenScanner.next();
            if (token.equals("x")) {
                // it is an x, do something
                board[row][col] = false;
                col++;
            } else if (token.equals("o")) {
                // it is an o, do something
                board[row][col] = true;
                col++;
            } else {
                // it is the end of the line, do something
                row++;
                col = 0;
            }
        }
        tokenScanner.close();
    }

    /**
     * Returns true if [row][col] is a valid position
     * in the board. That is both row and col need to
     * be between 0 (inclusive) and size.
     *
     * @param row index for the row
     * @param col index for the column
     * @return true if [row][col] is valid, false otherwise.
     */
    public boolean validPosition(int row, int col) {
        if (row >= 0 && row < size() && col >= 0 && col < size()) {
            return true;
        }
        return false;
    }

    /**
     * Play (toggle the light) at [row][col], also
     * toggling the four adjacent positions.
     * If this is called when the game is over, then do nothing.
     * If row or col is off the board, do nothing.
     * If a play is made, increment the count of number of moves.
     * If after the play, the game is over, then increment numWins.
     *
     * @param row index for the row
     * @param col index for the column
     */
    public void play(int row, int col) {
        if (isGameOver()) {
            return;
        }

        if (!validPosition(row, col)) {
            return;
        }

        board[row][col] = !board[row][col];

        if (validPosition(row - 1, col)) {
            board[row - 1][col] = !board[row - 1][col];
        }
        if (validPosition(row + 1, col)) {
            board[row + 1][col] = !board[row + 1][col];
        }
        if (validPosition(row, col - 1)) {
            board[row][col - 1] = !board[row][col - 1];
        }
        if (validPosition(row, col + 1)) {
            board[row][col + 1] = !board[row][col + 1];
        }

        numMoves++;

        if (isGameOver()) {
            numWins++;
        }

    }

    /**
     * Play (toggle the light) by button id. play(0)
     * should result in a call to play(0,0), and play(8)
     * in a 3x3 game, should result in a call to play(2,2).
     *
     * @param buttonNumber number of the button
     */
    public void play(int buttonNumber) {
        int row = buttonNumber / size;
        int col = buttonNumber % size;

        play(row, col);

    }

    /**
     * Returns the number of moves made in this game so far.
     *
     * @return number of moves made
     */
    public int numMoves() {
        return numMoves;
    }

    /**
     * Returns true if a light at [row][col] is on. It must
     * check if [row][col] is a valid position and if it is not,
     * then return false.
     *
     * @param row row of board
     * @param col col of board
     * @return returns true if a light at [row][col] is on, false otherwise.
     */
    public boolean isLightOn(int row, int col) {
        if (!validPosition(row, col)) {
            return false;
        }
        return board[row][col];

    }

    /**
     * Returns true if the full board is off, all lights are off.
     *
     * @return true if no lights are one, false otherwise
     */
    public boolean isGameOver() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col]) {
                    return false;
                }
            }

        }
        return true;
    }

    /**
     * Returns a string of the board in a format that matches
     * the format processed by initialized(String).
     *
     * @return string representation of the board.
     */
    public String toString() {
        String result = "";
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col]) {
                    result += "o";
                    result += " ";
                } else {
                    result += "x";
                    result += " ";

                }
            }
            // Add the pipe to signify end of row
            result += "|";

            // Add a newline if it's not the last row
            if (row < size - 1) {
                result += "\n";
            }
        }
        return result;
    }
}
