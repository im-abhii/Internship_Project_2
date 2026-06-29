package numbergame;

/**
 * RoundResult.java
 * ----------------
 * A simple data class (POJO) that stores the outcome of one completed round.
 * After each round ends, a RoundResult is created and passed to GameStats
 * so we can build the history table and calculate statistics.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class RoundResult {

    // -------------------------
    // Fields
    // -------------------------
    private final int roundNumber;       // Which round this was (1, 2, 3...)
    private final Difficulty difficulty; // Difficulty level chosen for this round
    private final int attemptsUsed;      // How many guesses the player made
    private final boolean won;           // true = player won, false = player lost
    private final int secretNumber;      // The actual number that was to be guessed

    // -------------------------
    // Constructor
    // -------------------------

    /**
     * Creates a record for one finished round.
     *
     * @param roundNumber  Sequential round number (starts at 1)
     * @param difficulty   The Difficulty enum value chosen by the player
     * @param attemptsUsed Number of guesses the player used
     * @param won          Whether the player guessed correctly
     * @param secretNumber The hidden number that was generated
     */
    public RoundResult(int roundNumber, Difficulty difficulty,
                       int attemptsUsed, boolean won, int secretNumber) {
        this.roundNumber = roundNumber;
        this.difficulty = difficulty;
        this.attemptsUsed = attemptsUsed;
        this.won = won;
        this.secretNumber = secretNumber;
    }

    // -------------------------
    // Getters
    // -------------------------

    /** Returns the round number (1-indexed). */
    public int getRoundNumber() {
        return roundNumber;
    }

    /** Returns the difficulty level used in this round. */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /** Returns how many guesses the player used in this round. */
    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    /** Returns true if the player guessed the number correctly. */
    public boolean isWon() {
        return won;
    }

    /** Returns the secret number that was generated for this round. */
    public int getSecretNumber() {
        return secretNumber;
    }

    /**
     * Returns a human-readable outcome string: "Won ✓" or "Lost ✗".
     * Used in the history table inside SummaryDialog.
     */
    public String getOutcomeLabel() {
        return won ? "Won ✓" : "Lost ✗";
    }
}
