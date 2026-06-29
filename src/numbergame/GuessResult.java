package numbergame;

/**
 * GuessResult.java
 * ----------------
 * Enum representing all possible outcomes after a player submits a guess.
 * GameLogic returns one of these values so the UI knows what message to show.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public enum GuessResult {

    /** Player guessed the exact secret number — they win! */
    CORRECT,

    /** Guess is higher than the secret number; attempts still remain. */
    TOO_HIGH,

    /** Guess is lower than the secret number; attempts still remain. */
    TOO_LOW,

    /** Guess is higher than the secret number AND this was the last attempt. */
    TOO_HIGH_LOST,

    /** Guess is lower than the secret number AND this was the last attempt. */
    TOO_LOW_LOST
}
