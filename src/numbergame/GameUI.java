package numbergame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * GameUI.java
 * -----------
 * The main JFrame of the Number Guessing Game. This class:
 *   - Assembles all panels (Header, Guess, Feedback, Attempts, Score)
 *   - Wires up all action listeners and event handlers
 *   - Coordinates the full game flow:
 *       difficulty selection → start round → process guesses → show outcome
 *       → ask play again → update history → show summary
 *
 * Think of this as the "controller" in an MVC pattern.
 * It delegates rendering to panels and logic to GameLogic.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class GameUI extends JFrame {

    // =========================================================
    // Fields — UI Components
    // =========================================================
    private HeaderPanel   headerPanel;
    private GuessPanel    guessPanel;
    private FeedbackPanel feedbackPanel;
    private AttemptsPanel attemptsPanel;
    private ScorePanel    scorePanel;

    // Bottom action buttons
    private JButton playAgainButton;
    private JButton resetButton;
    private JButton historyButton;
    private JButton exitButton;

    // =========================================================
    // Fields — Game State
    // =========================================================
    private GameLogic  gameLogic;   // Current round's logic engine
    private GameStats  gameStats;   // Cumulative session statistics
    private int        roundNumber; // Which round we're on (starts at 1)
    private boolean    roundActive; // True while a round is in progress

    // =========================================================
    // Constructor
    // =========================================================

    /** Creates and displays the main game window. */
    public GameUI() {
        // Initialize data objects
        gameStats  = new GameStats();
        roundNumber = 1;
        roundActive = false;

        // Initialize with default difficulty; will be reset when game starts
        gameLogic = new GameLogic(Difficulty.MEDIUM);

        // Configure JFrame
        setTitle("Number Guessing Game — OIBSIP Internship");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // Handle via custom listener
        setSize(920, 640);
        setMinimumSize(new Dimension(780, 560));
        setLocationRelativeTo(null); // Center on screen

        buildUI();
        attachListeners();

        setVisible(true);

        // Focus the guess input on startup
        SwingUtilities.invokeLater(() -> guessPanel.focusInput());
    }

    // =========================================================
    // UI Construction
    // =========================================================

    /** Constructs and arranges all panels inside the JFrame. */
    private void buildUI() {
        // Set the window background
        getContentPane().setBackground(Utils.COLOR_BG);
        setLayout(new BorderLayout(0, 0));

        // ---- 1. Header (NORTH) ----
        headerPanel = new HeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // ---- 2. Center Split (CENTER) ----
        // Left = game interaction | Right = stats sidebar
        JPanel centerPanel = new JPanel(new BorderLayout(12, 0));
        centerPanel.setBackground(Utils.COLOR_BG);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(12, 14, 8, 14));

        // Left column: guess input + feedback + attempts stacked vertically
        JPanel leftColumn = new JPanel();
        leftColumn.setLayout(new BoxLayout(leftColumn, BoxLayout.Y_AXIS));
        leftColumn.setBackground(Utils.COLOR_BG);

        guessPanel    = new GuessPanel();
        feedbackPanel = new FeedbackPanel();
        attemptsPanel = new AttemptsPanel();

        guessPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        feedbackPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        attemptsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftColumn.add(guessPanel);
        leftColumn.add(Box.createVerticalStrut(10));
        leftColumn.add(feedbackPanel);
        leftColumn.add(Box.createVerticalStrut(10));
        leftColumn.add(attemptsPanel);
        leftColumn.add(Box.createVerticalGlue());

        centerPanel.add(leftColumn, BorderLayout.CENTER);

        // Right column: statistics sidebar (fixed width)
        scorePanel = new ScorePanel(gameStats);
        scorePanel.setPreferredSize(new Dimension(200, 0));
        centerPanel.add(scorePanel, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);

        // ---- 3. Bottom Buttons (SOUTH) ----
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(Utils.COLOR_BG);
        southPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Utils.COLOR_BORDER),
                BorderFactory.createEmptyBorder(10, 14, 12, 14)
        ));

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonRow.setBackground(Utils.COLOR_BG);

        playAgainButton = Utils.createPrimaryButton("Play Again", 120);
        resetButton     = Utils.createSecondaryButton("Reset", 100);
        historyButton   = Utils.createSecondaryButton("History", 100);
        exitButton      = Utils.createSecondaryButton("Exit", 90);

        buttonRow.add(playAgainButton);
        buttonRow.add(resetButton);
        buttonRow.add(historyButton);
        buttonRow.add(exitButton);

        southPanel.add(buttonRow, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        // Initial UI state — show defaults before the first guess
        attemptsPanel.reset(gameLogic.getMaxAttempts());
        guessPanel.updateRangeLabel(Difficulty.MEDIUM);
    }

    // =========================================================
    // Event Listeners
    // =========================================================

    /** Wires up all button clicks and keyboard events. */
    private void attachListeners() {

        // ---- Guess button click ----
        guessPanel.getGuessButton().addActionListener(e -> handleGuess());

        // ---- Enter key in the text field ----
        guessPanel.getGuessField().addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleGuess();
                }
            }
        });

        // ---- Difficulty combo box change ----
        // When the player changes difficulty before or between rounds, update UI
        guessPanel.getGuessField(); // just referencing to trigger initialization
        // We attach to the combo box via getGuessPanel's internal combo
        // We need to expose a listener method — do it through a component change
        // We'll detect combo change by overriding in GuessPanel via an accessor
        // For simplicity: listen on the panel's combo box directly
        JComboBox<?>[] combos = findComboBoxes(guessPanel);
        if (combos.length > 0) {
            combos[0].addActionListener(e -> {
                if (!roundActive) {
                    Difficulty selected = guessPanel.getSelectedDifficulty();
                    gameLogic.changeDifficulty(selected);
                    guessPanel.updateRangeLabel(selected);
                    attemptsPanel.reset(selected.getMaxAttempts());
                }
            });
        }

        // ---- Play Again button ----
        playAgainButton.addActionListener(e -> startNewRound(guessPanel.getSelectedDifficulty()));

        // ---- Reset button ----
        resetButton.addActionListener(e -> handleReset());

        // ---- History button ----
        historyButton.addActionListener(e -> {
            SummaryDialog dialog = new SummaryDialog(this, gameStats);
            dialog.setVisible(true);
        });

        // ---- Exit button ----
        exitButton.addActionListener(e -> handleExit());

        // ---- Window close (X button) ----
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit();
            }
        });
    }

    // =========================================================
    // Core Game Flow Methods
    // =========================================================

    /**
     * Starts a brand-new round with the specified difficulty.
     * Resets the game logic, clears all panels, and updates the header.
     *
     * @param difficulty The difficulty to use for this round
     */
    private void startNewRound(Difficulty difficulty) {
        gameLogic.changeDifficulty(difficulty);
        roundActive = true;

        // Reset all UI panels
        guessPanel.clearInput();
        guessPanel.updateRangeLabel(difficulty);
        guessPanel.setInputEnabled(true);
        guessPanel.setDifficultyEnabled(false); // Lock difficulty during play

        feedbackPanel.reset();
        attemptsPanel.reset(difficulty.getMaxAttempts());
        headerPanel.updateSubtitle(roundNumber, difficulty);

        // Focus the input field
        SwingUtilities.invokeLater(() -> guessPanel.focusInput());
    }

    /**
     * Processes a guess submitted by the player.
     * Validates input, calls GameLogic, updates UI, and checks game-over.
     */
    private void handleGuess() {
        // If no active round, start one automatically
        if (!roundActive) {
            startNewRound(guessPanel.getSelectedDifficulty());
        }

        // Don't process if the game is already over
        if (gameLogic.isGameOver()) return;

        // ---- Validate input ----
        String rawInput = guessPanel.getGuessText();
        int guess;
        try {
            guess = Utils.parseGuess(rawInput, gameLogic.getDifficulty());
        } catch (IllegalArgumentException ex) {
            Utils.showError(this, ex.getMessage());
            guessPanel.clearInput();
            return;
        }

        // ---- Process the guess ----
        GuessResult result = gameLogic.makeGuess(guess);

        // Update feedback and history
        feedbackPanel.showFeedback(result);
        feedbackPanel.addGuessToHistory(guess, result, gameLogic.getAttemptsUsed());

        // Update attempt counters and progress bar
        attemptsPanel.update(gameLogic.getAttemptsUsed(), gameLogic.getMaxAttempts());

        // Clear the input field and re-focus
        guessPanel.clearInput();

        // ---- Check for hint ----
        if (gameLogic.shouldRevealHint()) {
            String hint = gameLogic.getHint();
            feedbackPanel.showHint(hint);
        }

        // ---- Check win / loss ----
        if (gameLogic.isGameOver()) {
            if (gameLogic.isWon()) {
                handleWin();
            } else {
                handleLoss();
            }
        }
    }

    /**
     * Handles a winning round:
     *   - Plays a beep
     *   - Shows congratulations dialog
     *   - Records the round in stats
     *   - Asks to play again
     */
    private void handleWin() {
        Utils.playBeep();

        // Lock inputs
        guessPanel.setInputEnabled(false);
        roundActive = false;

        // Record the round
        RoundResult result = new RoundResult(
                roundNumber,
                gameLogic.getDifficulty(),
                gameLogic.getAttemptsUsed(),
                true,
                gameLogic.getSecretNumber()
        );
        gameStats.recordRound(result);
        scorePanel.refresh();
        roundNumber++;

        // Show win dialog
        String msg = "Congratulations!\n\n"
                + "You guessed the number " + gameLogic.getSecretNumber()
                + " correctly!\nAttempts used: " + gameLogic.getAttemptsUsed()
                + " / " + gameLogic.getMaxAttempts();
        Utils.showInfo(this, msg, "You Won!");

        // Ask play again
        askPlayAgain();
    }

    /**
     * Handles a losing round:
     *   - Plays a beep
     *   - Shows the "you lost" dialog with the secret number
     *   - Records the round in stats
     *   - Asks to play again
     */
    private void handleLoss() {
        Utils.playBeep();

        // Lock inputs
        guessPanel.setInputEnabled(false);
        roundActive = false;

        // Record the round
        RoundResult result = new RoundResult(
                roundNumber,
                gameLogic.getDifficulty(),
                gameLogic.getAttemptsUsed(),
                false,
                gameLogic.getSecretNumber()
        );
        gameStats.recordRound(result);
        scorePanel.refresh();
        roundNumber++;

        // Show loss dialog
        String msg = "You ran out of attempts!\n\n"
                + "The correct number was: " + gameLogic.getSecretNumber() + "\n"
                + "Better luck next time!";
        Utils.showInfo(this, msg, "Game Over");

        // Ask play again
        askPlayAgain();
    }

    /**
     * Shows a "Play Again?" dialog.
     * If Yes: starts a new round with the same difficulty.
     * If No: shows the session summary and stays on the screen.
     */
    private void askPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Would you like to play again?",
                "Play Again?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            guessPanel.setDifficultyEnabled(true);
            startNewRound(guessPanel.getSelectedDifficulty());
        } else {
            // Show session summary and let them use the buttons freely
            guessPanel.setDifficultyEnabled(true);
            guessPanel.setInputEnabled(false);

            // Auto-show summary if at least one game has been played
            if (gameStats.hasGamesPlayed()) {
                SummaryDialog dialog = new SummaryDialog(this, gameStats);
                dialog.setVisible(true);
            }
        }
    }

    /**
     * Handles the Reset button:
     * Abandons the current round (no score recorded) and starts fresh.
     */
    private void handleReset() {
        if (roundActive) {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Reset the current round?\nYour progress for this round will be lost.",
                    "Reset Round",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (confirm != JOptionPane.YES_OPTION) return;
        }

        roundActive = false;
        guessPanel.setDifficultyEnabled(true);
        guessPanel.setInputEnabled(true);
        feedbackPanel.reset();

        Difficulty difficulty = guessPanel.getSelectedDifficulty();
        gameLogic.changeDifficulty(difficulty);
        attemptsPanel.reset(difficulty.getMaxAttempts());
        headerPanel.updateSubtitle(roundNumber, difficulty);

        guessPanel.clearInput();
    }

    /**
     * Handles the Exit button and the window's X button.
     * Shows an "Are you sure?" confirmation dialog.
     */
    private void handleExit() {
        // Show summary first if games were played
        if (gameStats.hasGamesPlayed()) {
            int viewSummary = JOptionPane.showConfirmDialog(
                    this,
                    "View game summary before exiting?",
                    "Before You Go...",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (viewSummary == JOptionPane.YES_OPTION) {
                SummaryDialog dialog = new SummaryDialog(this, gameStats);
                dialog.setVisible(true);
            }
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit?",
                "Exit Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    // =========================================================
    // Utility Helpers
    // =========================================================

    /**
     * Searches a container for JComboBox components (used to attach
     * the difficulty change listener without modifying GuessPanel's internals).
     *
     * @param container The component tree to search
     * @return Array of found JComboBox instances
     */
    @SuppressWarnings("unchecked")
    private JComboBox<?>[] findComboBoxes(Container container) {
        java.util.List<JComboBox<?>> found = new java.util.ArrayList<>();
        for (Component c : container.getComponents()) {
            if (c instanceof JComboBox) {
                found.add((JComboBox<?>) c);
            } else if (c instanceof Container) {
                JComboBox<?>[] nested = findComboBoxes((Container) c);
                for (JComboBox<?> cb : nested) found.add(cb);
            }
        }
        return found.toArray(new JComboBox[0]);
    }
}
