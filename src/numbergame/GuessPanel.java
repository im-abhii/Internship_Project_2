package numbergame;

import javax.swing.*;
import java.awt.*;

/**
 * GuessPanel.java
 * ---------------
 * Contains the difficulty selector, range label, guess input field,
 * and the Guess button. This is the primary interaction area of the game.
 *
 * The class exposes:
 *   - getDifficulty()  → what difficulty the combo box shows
 *   - getGuessText()   → the raw text in the input field
 *   - clearInput()     → clears the text field after a guess
 *   - setEnabled()     → locks/unlocks controls during game-over state
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class GuessPanel extends JPanel {

    // -------------------------
    // Fields
    // -------------------------
    private JComboBox<Difficulty> difficultyCombo;  // Easy / Medium / Hard selector
    private JLabel rangeLabel;                       // "Guess a number between 1 and 100"
    private JTextField guessField;                  // Player types their guess here
    private JButton guessButton;                    // Submits the guess

    // -------------------------
    // Constructor
    // -------------------------

    /** Builds the panel with all input controls arranged vertically. */
    public GuessPanel() {
        setLayout(new GridBagLayout());
        setBackground(Utils.COLOR_BG);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // ---- Difficulty Card ----
        JPanel diffCard = Utils.createCard(new FlowLayout(FlowLayout.LEFT, 8, 4));

        JLabel diffLabel = new JLabel("Difficulty:");
        diffLabel.setFont(Utils.FONT_HEADING);
        diffLabel.setForeground(Utils.COLOR_TEXT);

        difficultyCombo = new JComboBox<>(Difficulty.values());
        difficultyCombo.setSelectedItem(Difficulty.MEDIUM); // Default to Medium
        difficultyCombo.setFont(Utils.FONT_BODY);
        difficultyCombo.setBackground(Color.WHITE);
        difficultyCombo.setFocusable(false);
        difficultyCombo.setPreferredSize(new Dimension(120, 30));

        diffCard.add(diffLabel);
        diffCard.add(difficultyCombo);

        gbc.gridy = 0;
        add(diffCard, gbc);

        // ---- Range Label Card ----
        JPanel rangeCard = Utils.createCard(new BorderLayout());

        rangeLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        rangeLabel.setFont(Utils.FONT_RANGE);
        rangeLabel.setForeground(Utils.COLOR_LABEL);

        rangeCard.add(rangeLabel, BorderLayout.CENTER);

        gbc.gridy = 1;
        add(rangeCard, gbc);

        // ---- Guess Input Card ----
        JPanel inputCard = Utils.createCard(new GridBagLayout());

        GridBagConstraints igbc = new GridBagConstraints();
        igbc.insets = new Insets(4, 4, 4, 4);

        JLabel yourGuessLabel = new JLabel("Your Guess:");
        yourGuessLabel.setFont(Utils.FONT_HEADING);
        yourGuessLabel.setForeground(Utils.COLOR_TEXT);
        igbc.gridx = 0; igbc.gridy = 0; igbc.gridwidth = 2;
        inputCard.add(yourGuessLabel, igbc);

        // Text field — styled with a bottom border feel
        guessField = new JTextField(12);
        guessField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Utils.COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        guessField.setPreferredSize(new Dimension(160, 40));

        igbc.gridx = 0; igbc.gridy = 1; igbc.gridwidth = 1;
        igbc.weightx = 1.0; igbc.fill = GridBagConstraints.HORIZONTAL;
        inputCard.add(guessField, igbc);

        guessButton = Utils.createPrimaryButton("Guess  →", 110);
        igbc.gridx = 1; igbc.gridy = 1; igbc.weightx = 0;
        igbc.fill = GridBagConstraints.NONE;
        inputCard.add(guessButton, igbc);

        gbc.gridy = 2;
        add(inputCard, gbc);
    }

    // -------------------------
    // Getters & Controls
    // -------------------------

    /** Returns the currently selected Difficulty from the combo box. */
    public Difficulty getSelectedDifficulty() {
        return (Difficulty) difficultyCombo.getSelectedItem();
    }

    /** Returns the raw text currently in the guess input field. */
    public String getGuessText() {
        return guessField.getText();
    }

    /** Clears the input field — called after processing each guess. */
    public void clearInput() {
        guessField.setText("");
        guessField.requestFocusInWindow();
    }

    /** Gives keyboard focus to the guess field on game start. */
    public void focusInput() {
        guessField.requestFocusInWindow();
    }

    /**
     * Updates the range label whenever difficulty or game start occurs.
     *
     * @param difficulty The newly active difficulty
     */
    public void updateRangeLabel(Difficulty difficulty) {
        rangeLabel.setText("Guess a number between "
                + difficulty.getMinRange() + " and " + difficulty.getMaxRange());
    }

    /**
     * Locks or unlocks the guess input and button.
     * Locked when the game is over (to prevent extra guesses after round ends).
     *
     * @param enabled true = accept input; false = block input
     */
    public void setInputEnabled(boolean enabled) {
        guessField.setEnabled(enabled);
        guessButton.setEnabled(enabled);
    }

    /**
     * Locks or unlocks the difficulty combo box.
     * Locked once a game is in progress to prevent mid-game difficulty change.
     *
     * @param enabled true = allow selection; false = lock selection
     */
    public void setDifficultyEnabled(boolean enabled) {
        difficultyCombo.setEnabled(enabled);
    }

    /** Returns the Guess button so GameUI can attach its ActionListener. */
    public JButton getGuessButton() {
        return guessButton;
    }

    /** Returns the guess text field so GameUI can attach an Enter key listener. */
    public JTextField getGuessField() {
        return guessField;
    }
}
