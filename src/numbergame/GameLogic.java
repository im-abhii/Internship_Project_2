package numbergame;

import java.util.Random;

/**
 * GameLogic.java
 * --------------
 * The brain of the game. Manages the current round's state:
 *   - Generates the secret random number
 *   - Processes each guess and returns the result
 *   - Tracks attempts used / remaining
 *   - Decides when to reveal the hint
 *
 * This class has zero Swing/UI imports — it is pure game logic.
 * GameUI calls into this class and reacts to the GuessResult it receives.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class GameLogic {

    // -------------------------
    // Fields
    // -------------------------
    private Difficulty difficulty;   // Current difficulty (EASY / MEDIUM / HARD)
    private int secretNumber;        // The random number the player must guess
    private int attemptsUsed;        // How many guesses have been made so far
    private boolean gameOver;        // True once the round ends (win OR loss)
    private boolean won;             // True only if the player guessed correctly
    private boolean hintUsed;        // True once a hint has been given (one per round)
    private final Random random;     // Reusable Random instance

    // Hint is revealed after this many wrong guesses:
    private static final int HINT_TRIGGER_AFTER = 3;

    // -------------------------
    // Constructor
    // -------------------------

    /**
     * Creates a new GameLogic instance for the given difficulty.
     * Immediately generates a secret number and resets all counters.
     *
     * @param difficulty The difficulty level chosen by the player
     */
    public GameLogic(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.random = new Random();
        startNewRound();
    }

    // -------------------------
    // Round Control
    // -------------------------

    /**
     * Starts a fresh round with the SAME difficulty.
     * Generates a new secret number and resets all state.
     * Called when the player clicks "Play Again" or "Reset".
     */
    public void startNewRound() {
        // Pick a random number in [minRange, maxRange] inclusive
        int min = difficulty.getMinRange();
        int max = difficulty.getMaxRange();
        secretNumber = random.nextInt(max - min + 1) + min;

        attemptsUsed = 0;
        gameOver = false;
        won = false;
        hintUsed = false;
    }

    /**
     * Changes the difficulty and starts a fresh round immediately.
     * Called when the player selects a different difficulty before playing.
     *
     * @param newDifficulty The newly selected difficulty
     */
    public void changeDifficulty(Difficulty newDifficulty) {
        this.difficulty = newDifficulty;
        startNewRound();
    }

    // -------------------------
    // Core Guess Processing
    // -------------------------

    /**
     * Processes a player's guess and returns the appropriate GuessResult.
     * Increments the attempt counter and checks win/loss conditions.
     *
     * @param guess The integer value the player guessed
     * @return A GuessResult enum value indicating what happened
     */
    public GuessResult makeGuess(int guess) {
        // Should never be called after game over, but guard just in case
        if (gameOver) {
            return GuessResult.CORRECT; // fallback, shouldn't happen
        }

        attemptsUsed++;

        // --- Win condition ---
        if (guess == secretNumber) {
            gameOver = true;
            won = true;
            return GuessResult.CORRECT;
        }

        // --- Loss condition: last attempt used up ---
        boolean lastAttempt = (attemptsUsed >= difficulty.getMaxAttempts());

        if (lastAttempt) {
            gameOver = true;
            won = false;
            return guess > secretNumber ? GuessResult.TOO_HIGH_LOST : GuessResult.TOO_LOW_LOST;
        }

        // --- Still in game ---
        return guess > secretNumber ? GuessResult.TOO_HIGH : GuessResult.TOO_LOW;
    }

    // -------------------------
    // Hint System
    // -------------------------

    /**
     * Checks if the hint should now be revealed to the player.
     * The hint triggers after HINT_TRIGGER_AFTER wrong guesses,
     * but only if it hasn't already been shown this round.
     *
     * @return true if it's time to show the hint
     */
    public boolean shouldRevealHint() {
        return !hintUsed && attemptsUsed >= HINT_TRIGGER_AFTER && !gameOver;
    }

    /**
     * Generates and returns the hint message.
     * Only one hint is given per round (marked by hintUsed flag).
     *
     * Hint priority:
     *   1. Divisible by 5   → "The number is divisible by 5."
     *   2. Even              → "The number is even."
     *   3. Odd (fallback)   → "The number is odd."
     *   + Always adds a range clue based on the secret's position.
     *
     * @return Hint string, or null if hint already given or not yet triggered
     */
    public String getHint() {
        if (hintUsed) return null;
        hintUsed = true;

        // Build the primary mathematical hint
        String mathHint;
        if (secretNumber % 5 == 0) {
            mathHint = "The number is divisible by 5.";
        } else if (secretNumber % 2 == 0) {
            mathHint = "The number is even.";
        } else {
            mathHint = "The number is odd.";
        }

        // Build a range clue — split the number space into quarters
        int range = difficulty.getMaxRange() - difficulty.getMinRange();
        int quarter = range / 4;
        int min = difficulty.getMinRange();

        String rangeHint;
        if (secretNumber <= min + quarter) {
            rangeHint = "It's in the lower quarter of the range.";
        } else if (secretNumber <= min + 2 * quarter) {
            rangeHint = "It's in the lower-middle part of the range.";
        } else if (secretNumber <= min + 3 * quarter) {
            rangeHint = "It's in the upper-middle part of the range.";
        } else {
            rangeHint = "It's in the upper quarter of the range.";
        }

        return mathHint + " " + rangeHint;
    }

    // -------------------------
    // Getters
    // -------------------------

    /** Returns the current difficulty level. */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /** Returns how many guesses the player has made so far. */
    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    /** Returns how many guesses the player still has left. */
    public int getAttemptsLeft() {
        return difficulty.getMaxAttempts() - attemptsUsed;
    }

    /** Returns the maximum attempts allowed for this difficulty. */
    public int getMaxAttempts() {
        return difficulty.getMaxAttempts();
    }

    /** Returns true once the round is over (won or lost). */
    public boolean isGameOver() {
        return gameOver;
    }

    /** Returns true if the player guessed the number correctly. */
    public boolean isWon() {
        return won;
    }

    /** Returns the secret number (only reveal this on game over!). */
    public int getSecretNumber() {
        return secretNumber;
    }

    /** Returns true if the hint has already been shown this round. */
    public boolean isHintUsed() {
        return hintUsed;
    }
}
