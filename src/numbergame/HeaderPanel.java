package numbergame;

import javax.swing.*;
import java.awt.*;

/**
 * HeaderPanel.java
 * ----------------
 * The blue banner at the top of the window.
 * Displays the game title and subtitle (current difficulty + round).
 * Uses a solid blue background with white text — clean and prominent.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class HeaderPanel extends JPanel {

    // -------------------------
    // Fields
    // -------------------------
    private JLabel subtitleLabel; // Shows "Round X  |  Difficulty: Medium" etc.

    // -------------------------
    // Constructor
    // -------------------------

    /** Builds the header panel with title and a subtitle line. */
    public HeaderPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Utils.COLOR_ACCENT);
        setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        // --- Title ---
        JLabel titleLabel = new JLabel("Number Guessing Game");
        titleLabel.setFont(Utils.FONT_TITLE);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // --- Subtitle ---
        subtitleLabel = new JLabel("Select a difficulty and start guessing!");
        subtitleLabel.setFont(Utils.FONT_BODY);
        subtitleLabel.setForeground(new Color(210, 230, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(titleLabel);
        add(Box.createVerticalStrut(4));
        add(subtitleLabel);
    }

    // -------------------------
    // Public Update Method
    // -------------------------

    /**
     * Updates the subtitle text shown below the main title.
     * Called by GameUI whenever a new round starts or difficulty changes.
     *
     * @param round      Current round number
     * @param difficulty The active difficulty level
     */
    public void updateSubtitle(int round, Difficulty difficulty) {
        subtitleLabel.setText("Round " + round + "  |  Difficulty: " + difficulty.getLabel()
                + "  |  Range: 1 – " + difficulty.getMaxRange());
    }
}
