package numbergame;

import javax.swing.*;
import java.awt.*;

/**
 * ScorePanel.java
 * ---------------
 * The right-side sidebar panel showing live statistics:
 *   - Games Played
 *   - Games Won
 *   - Games Lost
 *   - Win Percentage
 *   - Best Score (fewest attempts in a win)
 *   - Average Attempts
 *
 * All values are pulled from a GameStats instance.
 * The GameUI calls refresh() after every round ends.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class ScorePanel extends JPanel {

    // -------------------------
    // Fields — Value Labels
    // These are updated by refresh()
    // -------------------------
    private JLabel playedValue;
    private JLabel wonValue;
    private JLabel lostValue;
    private JLabel winPctValue;
    private JLabel bestScoreValue;
    private JLabel avgAttemptsValue;

    // Reference to the stats data source
    private final GameStats stats;

    // -------------------------
    // Constructor
    // -------------------------

    /**
     * Builds the stats sidebar card.
     *
     * @param stats The shared GameStats object maintained by GameUI
     */
    public ScorePanel(GameStats stats) {
        this.stats = stats;
        setLayout(new BorderLayout());
        setBackground(Utils.COLOR_BG);

        // Outer card
        JPanel card = Utils.createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.weightx = 1.0;

        // ---- Section Title ----
        JLabel title = new JLabel("Statistics");
        title.setFont(Utils.FONT_HEADING);
        title.setForeground(Utils.COLOR_LABEL);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        // Separator
        JSeparator sep = new JSeparator();
        sep.setForeground(Utils.COLOR_BORDER);
        gbc.gridy = 1;
        card.add(sep, gbc);

        gbc.gridwidth = 1;

        // ---- Stat Rows ----
        int row = 2;

        playedValue    = addStatRow(card, gbc, row++, "Games Played", "0");
        wonValue       = addStatRow(card, gbc, row++, "Games Won",    "0");
        lostValue      = addStatRow(card, gbc, row++, "Games Lost",   "0");
        winPctValue    = addStatRow(card, gbc, row++, "Win Rate",     "0%");
        bestScoreValue = addStatRow(card, gbc, row++, "Best Score",   "—");
        avgAttemptsValue = addStatRow(card, gbc, row++, "Avg Attempts", "—");

        add(card, BorderLayout.CENTER);
    }

    // -------------------------
    // Helper: Add One Stat Row
    // -------------------------

    /**
     * Adds a label + value pair to the stats grid and returns the value label
     * so we can update it later via refresh().
     *
     * @param panel The container panel (card)
     * @param gbc   GridBagConstraints to reuse
     * @param row   Which grid row to use
     * @param labelText The stat name (left column)
     * @param defaultVal Initial display value (right column)
     * @return The JLabel for the value so it can be updated later
     */
    private JLabel addStatRow(JPanel panel, GridBagConstraints gbc,
                               int row, String labelText, String defaultVal) {

        JLabel nameLabel = new JLabel(labelText + ":");
        nameLabel.setFont(Utils.FONT_BODY);
        nameLabel.setForeground(Utils.COLOR_LABEL);
        gbc.gridx = 0; gbc.gridy = row; gbc.anchor = GridBagConstraints.WEST;
        panel.add(nameLabel, gbc);

        JLabel valueLabel = new JLabel(defaultVal);
        valueLabel.setFont(Utils.FONT_BODY_BOLD);
        valueLabel.setForeground(Utils.COLOR_TEXT);
        gbc.gridx = 1; gbc.gridy = row; gbc.anchor = GridBagConstraints.EAST;
        panel.add(valueLabel, gbc);

        return valueLabel;
    }

    // -------------------------
    // Public Refresh Method
    // -------------------------

    /**
     * Reads from the GameStats object and refreshes all displayed values.
     * Called by GameUI after every round ends.
     */
    public void refresh() {
        playedValue.setText(String.valueOf(stats.getGamesPlayed()));

        wonValue.setText(String.valueOf(stats.getGamesWon()));
        wonValue.setForeground(stats.getGamesWon() > 0 ? Utils.COLOR_SUCCESS : Utils.COLOR_TEXT);

        lostValue.setText(String.valueOf(stats.getGamesLost()));
        lostValue.setForeground(stats.getGamesLost() > 0 ? Utils.COLOR_ERROR : Utils.COLOR_TEXT);

        // Win percentage — formatted to 1 decimal place
        if (stats.getGamesPlayed() > 0) {
            winPctValue.setText(String.format("%.1f%%", stats.getWinPercentage()));
        } else {
            winPctValue.setText("—");
        }

        // Best score — 0 means no wins yet
        if (stats.getBestScore() > 0) {
            bestScoreValue.setText(stats.getBestScore() + " attempt"
                    + (stats.getBestScore() == 1 ? "" : "s"));
            bestScoreValue.setForeground(Utils.COLOR_SUCCESS);
        } else {
            bestScoreValue.setText("—");
            bestScoreValue.setForeground(Utils.COLOR_TEXT);
        }

        // Average attempts
        if (stats.getGamesPlayed() > 0) {
            avgAttemptsValue.setText(String.format("%.1f", stats.getAverageAttempts()));
        } else {
            avgAttemptsValue.setText("—");
        }

        revalidate();
        repaint();
    }
}
