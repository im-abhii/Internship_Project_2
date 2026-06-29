package numbergame;

/**
 * Difficulty.java
 * ---------------
 * Defines the three difficulty levels for the Number Guessing Game.
 * Each level has a specific number range and maximum attempt count.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public enum Difficulty {

    EASY("Easy", 1, 50, 10),
    MEDIUM("Medium", 1, 100, 7),
    HARD("Hard", 1, 200, 5);

    // -------------------------
    // Fields
    // -------------------------
    private final String label;       // Display name shown in UI
    private final int minRange;       // Smallest possible secret number
    private final int maxRange;       // Largest possible secret number
    private final int maxAttempts;    // How many guesses the player gets

    // -------------------------
    // Constructor
    // -------------------------
    Difficulty(String label, int minRange, int maxRange, int maxAttempts) {
        this.label = label;
        this.minRange = minRange;
        this.maxRange = maxRange;
        this.maxAttempts = maxAttempts;
    }

    // -------------------------
    // Getters
    // -------------------------

    /** Human-readable name (e.g., "Easy") used in combo boxes and dialogs. */
    public String getLabel() {
        return label;
    }

    /** The smallest number the secret can be (always 1). */
    public int getMinRange() {
        return minRange;
    }

    /** The largest number the secret can be (50/100/200 depending on level). */
    public int getMaxRange() {
        return maxRange;
    }

    /** Total number of guesses allowed for this difficulty level. */
    public int getMaxAttempts() {
        return maxAttempts;
    }

    /**
     * Override toString so that JComboBox displays the label
     * ("Easy", "Medium", "Hard") instead of the enum constant name.
     */
    @Override
    public String toString() {
        return label;
    }
}
