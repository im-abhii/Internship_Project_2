package numbergame;

import java.util.ArrayList;
import java.util.List;

/**
 * GameStats.java
 * --------------
 * Tracks cumulative statistics across all rounds played in the current session.
 * Each time a round ends, recordRound() is called with the result.
 * The ScorePanel and SummaryDialog read from this class to display data.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class GameStats {

    // -------------------------
    // Fields
    // -------------------------
    private int gamesPlayed;              // Total rounds completed
    private int gamesWon;                 // Rounds where player guessed correctly
    private int totalAttemptsUsed;        // Sum of attempts across all rounds
    private int bestScore;                // Lowest number of attempts used in a win
    private List<RoundResult> roundHistory; // Complete list of all round results

    // -------------------------
    // Constructor
    // -------------------------

    /** Creates a fresh stats tracker with all counters at zero. */
    public GameStats() {
        gamesPlayed = 0;
        gamesWon = 0;
        totalAttemptsUsed = 0;
        bestScore = Integer.MAX_VALUE; // No best score yet; will be set on first win
        roundHistory = new ArrayList<>();
    }

    // -------------------------
    // Core Method
    // -------------------------

    /**
     * Called at the end of each round to record what happened.
     * Updates all counters and adds the result to history.
     *
     * @param result The RoundResult object from the finished round
     */
    public void recordRound(RoundResult result) {
        gamesPlayed++;
        roundHistory.add(result);
        totalAttemptsUsed += result.getAttemptsUsed();

        if (result.isWon()) {
            gamesWon++;
            // Update best score: lower attempts = better score
            if (result.getAttemptsUsed() < bestScore) {
                bestScore = result.getAttemptsUsed();
            }
        }
    }

    // -------------------------
    // Getters & Calculated Stats
    // -------------------------

    /** Returns total number of rounds completed (won + lost). */
    public int getGamesPlayed() {
        return gamesPlayed;
    }

    /** Returns how many rounds the player won. */
    public int getGamesWon() {
        return gamesWon;
    }

    /** Returns how many rounds the player lost. */
    public int getGamesLost() {
        return gamesPlayed - gamesWon;
    }

    /**
     * Returns the win percentage as a double (0.0 to 100.0).
     * Returns 0.0 if no games have been played yet.
     */
    public double getWinPercentage() {
        if (gamesPlayed == 0) return 0.0;
        return (gamesWon * 100.0) / gamesPlayed;
    }

    /**
     * Returns the average number of attempts used per round.
     * Returns 0.0 if no games have been played yet.
     */
    public double getAverageAttempts() {
        if (gamesPlayed == 0) return 0.0;
        return (double) totalAttemptsUsed / gamesPlayed;
    }

    /**
     * Returns the best (lowest) attempt count across all won rounds.
     * Returns 0 if the player has not won any game yet.
     */
    public int getBestScore() {
        return bestScore == Integer.MAX_VALUE ? 0 : bestScore;
    }

    /** Returns the full list of round results for the history table. */
    public List<RoundResult> getRoundHistory() {
        return roundHistory;
    }

    /** Returns true if at least one game has been played. */
    public boolean hasGamesPlayed() {
        return gamesPlayed > 0;
    }
}
