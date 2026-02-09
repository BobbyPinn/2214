import org.junit.*;
import static org.junit.Assert.*;

/**
 * Reference test for Project 1 (LightsOff).
 */
public class Project1Test {

    private Project1 runner;

    /**
     * This sets up the test envirnment before each test is run.
     * Initialized Project1 instance s otaht every test starts with an independetn
     * object
     */
    @Before
    public void setup() {
        runner = new Project1();
    }

    /**
     * This sets up a board and checks if the size of the board is 3, number of.
     * wins, and number of wins is 0,
     * as the plpayer hasnt made a move yet
     * 
     */
    @Test
    public void testOne() {
        String aGame = "x o x | o o o | x o x |";
        runner.initialize(aGame);

        // What is the size of the board?
        assertEquals(3, runner.size());

        // How many moves have been made at this point?
        assertEquals(0, runner.numMoves());

        // How many games have been won?
        assertEquals(0, runner.numWins());

        // Is the light on at position 0,0, or at position 0,1, etc.
        // next three lines check the top row
        assertFalse(runner.isLightOn(0, 0));
        assertTrue(runner.isLightOn(0, 1));
        assertFalse(runner.isLightOn(0, 2));
        // i added these to check middle row
        assertTrue(runner.isLightOn(1, 0));
        assertTrue(runner.isLightOn(1, 1));
        assertTrue(runner.isLightOn(1, 2));
    }

    /**
     * Tests the index-based constructor.
     * Ensures that invalid indices make a valid board size
     * ans the move and win counters start at zero
     */
    @Test
    public void testIndexCostructor() {

        runner = new Project1(0);

        // What is the size of the board?
        assertEquals(5, runner.size());
        // How many moves have been made at this point?
        assertEquals(0, runner.numMoves());
        // How many games have been won?
        assertEquals(0, runner.numWins());

        // BoardIndex is below zero
        runner = new Project1(-1);

        // What is the size of the board?
        assertEquals(5, runner.size());
        // How many moves have been made at this point?
        assertEquals(0, runner.numMoves());
        // How many games have been won?
        assertEquals(0, runner.numWins());

        // Board is
        runner = new Project1(9999999);

        // What is the size of the board?
        assertEquals(5, runner.size());
        // How many moves have been made at this point?
        assertEquals(0, runner.numMoves());
        // How many games have been won?
        assertEquals(0, runner.numWins());

    }

    /**
     * Tests the string-based constructor.
     * makes sure the board is initialized correctly
     * and that the counters are set
     */
    @Test
    public void testStringConstructor() {

        runner = new Project1("x o x | o o o | x o x |");

        // What is the size of the board?
        assertEquals(3, runner.size());

        // How many moves have been made at this point?
        assertEquals(0, runner.numMoves());

        // How many games have been won?
        assertEquals(0, runner.numWins());

    }

    /**
     * Tests that the initialize method correclty parses.
     * the row sepererators when bulding the board
     */
    @Test
    public void testInitializeParsesRowSeperator() {
        String aGame = "x o | x o |";
        runner.initialize(aGame);

        // Row 1 (this ONLY works if token.equals("|") ran)
        assertFalse(runner.isLightOn(1, 0)); // x
        assertTrue(runner.isLightOn(0, 1)); // o

        assertEquals(2, runner.size());
    }

    /**
     * Tests that a single valid move can win a game on a 3x3 board.
     * then verifies that the game is over, win count, and move count are now 1
     */
    @Test
    public void testOneMoveWin() {
        String aGame = "x o x | o o o | x o x |";
        runner.initialize(aGame);

        // press the button in the center of the grid
        runner.play(4);
        // add asserts here to ensure that your game is working correctly
        assertTrue(runner.isGameOver());
        assertEquals(1, runner.numMoves());
        assertEquals(1, runner.numWins());
        // etc
    }

    /**
     * Tests the validposition method for out of bounds inputs.
     */
    @Test
    public void testValidPosition() {
        runner.initialize("x x | x x |");

        assertFalse(runner.validPosition(-1, 0));
        assertFalse(runner.validPosition(0, -1));
        assertFalse(runner.validPosition(2, 0));
        assertFalse(runner.validPosition(0, 2));

    }

    /**
     * Tests that playing a button tggles the selected ligh and its immeditate.
     * neighbors
     */
    @Test
    public void testPlayTogglesNeighbors() {
        String aGame = " x x x | x o x | x x x |";

        runner.initialize(aGame);
        runner.play(4);

        assertFalse(runner.isLightOn(1, 1));
        assertTrue(runner.isLightOn(0, 1));
        assertTrue(runner.isLightOn(2, 1));
        assertTrue(runner.isLightOn(1, 0));
        assertTrue(runner.isLightOn(1, 2));

    }

    /**
     * Tests the row col input play method.
     * veriefies that move count chagnes and invalid move handling
     */
    @Test
    public void testPlayRowCol() {
        String aGame = "x x x | x o x | x x x |";

        // Initialize a 3x3 game and play using row and column method
        runner.initialize(aGame);
        runner.play(1, 1);

        assertEquals(1, runner.numMoves());
        assertFalse(runner.isLightOn(1, 1));

        runner.play(1, 1);

        assertTrue(runner.isLightOn(1, 1));

        runner.initialize(aGame);
        runner.play(3, 3);

        assertEquals(0, runner.numMoves());

        runner.initialize(aGame);
        runner.play(1, 0);
        runner.play(0, 1);
        runner.play(2, 1);
        runner.play(2, 2);

    }

    /**
     * Tests playing the game using a single button number.
     */
    @Test
    public void testPlayButtonNumber() {
        String aGame = "x x x | x o x | x x x |";

        runner.initialize(aGame);
        runner.play(4);

        assertEquals(1, runner.numMoves());
        assertFalse(runner.isLightOn(1, 1));
    }

    /**
     * Tests that no moves are allowed after the game is over.
     */
    @Test
    public void testPlayAfterGameOver() {
        // initialize a board that is one move from a win
        String aGame = "x o x | o o o | x o x |";
        // initialize the runner to start the game
        runner.initialize(aGame);
        // play the winning move
        runner.play(4);

        assertTrue(runner.isGameOver());
        // makes sure number of wins is 1 after
        assertEquals(1, runner.numWins());

        // try to play again
        runner.play(4);

        assertEquals(1, runner.numMoves());
        assertEquals(1, runner.numWins());

    }

    /**
     * Tests the isLightOn method on an invalid position.
     */
    @Test
    public void testIsLightOn() {
        String aGame = "x o x | o o o | x o x |";
        // initialize the runner to start the game
        runner.initialize(aGame);
        assertFalse(runner.isLightOn(3, 3));
    }

    /**
     * Tests the toString method.
     * makes sure board is formatted properly
     */
    @Test
    public void testToString() {
        String aGame = "x o x | o o o | x o x |";
        // initialize the runner to start the game
        Project1 runner = new Project1();
        runner.initialize(aGame);

        String expected = "x o x |\n" +
                "o o o |\n" +
                "x o x |";

        assertEquals(expected, runner.toString());

    }

}
