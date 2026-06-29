package numbergame;

import javax.swing.*;
import java.awt.*;

/**
 * AttemptsPanel.java
 * ------------------
 * Displays the attempt counter (used / remaining) and a JProgressBar
 * that visually represents how many guesses are left in the current round.
 *
 * The progress bar starts full and drains as attempts are used.
 * Color shifts: blue (plenty left) → amber (low) → red (last attempt).
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class AttemptsPanel extends JPanel {

    // -------------------------
    // Fields
    // -------------------------
    private JLabel usedLabel;        // "Used: 3"
    private JLabel remainingLabel;   // "Remaining: 4"
    private JProgressBar progressBar; // Visual attempt counter

    // -------------------------
    // Constructor
    // -------------------------

    /** Builds the attempts card with counters and progress bar. */
    public AttemptsPanel() {
        setLayout(new BorderLayout());
        setBackground(Utils.COLOR_BG);

        JPanel card = Utils.createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);

        // ---- Section Title ----
        JLabel sectionTitle = new JLabel("Attempts");
        sectionTitle.setFont(Utils.FONT_HEADING);
        sectionTitle.setForeground(Utils.COLOR_LABEL);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        card.add(sectionTitle, gbc);

        // ---- Used / Remaining Counters ----
        gbc.gridwidth = 1;

        JLabel usedTitleLabel = new JLabel("Used:");
        usedTitleLabel.setFont(Utils.FONT_BODY);
        usedTitleLabel.setForeground(Utils.COLOR_LABEL);
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        card.add(usedTitleLabel, gbc);

        usedLabel = new JLabel("0");
        usedLabel.setFont(Utils.FONT_BODY_BOLD);
        usedLabel.setForeground(Utils.COLOR_TEXT);
        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        card.add(usedLabel, gbc);

        JLabel remainingTitleLabel = new JLabel("Remaining:");
        remainingTitleLabel.setFont(Utils.FONT_BODY);
        remainingTitleLabel.setForeground(Utils.COLOR_LABEL);
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST;
        card.add(remainingTitleLabel, gbc);

        remainingLabel = new JLabel("-");
        remainingLabel.setFont(Utils.FONT_BODY_BOLD);
        remainingLabel.setForeground(Utils.COLOR_ACCENT);
        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        card.add(remainingLabel, gbc);

        // ---- Progress Bar ----
        progressBar = new JProgressBar(0, 10); // Range will be updated dynamically
        progressBar.setValue(10);
        progressBar.setStringPainted(false);
        progressBar.setPreferredSize(new Dimension(0, 14));
        progressBar.setBackground(Utils.COLOR_PROGRESS_BG);
        progressBar.setForeground(Utils.COLOR_PROGRESS);
        progressBar.setBorderPainted(false);

        // Custom UI for rounded progress bar appearance
        progressBar.setUI(new javax.swing.plaf.basic.BasicProgressBarUI() {
            @Override
            protected Color getSelectionBackground() { return Utils.COLOR_TEXT; }
            @Override
            protected Color getSelectionForeground() { return Color.WHITE; }

            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int w = c.getWidth();
                int h = c.getHeight();
                int arc = h; // Fully rounded ends

                // Track background
                g2.setColor(Utils.COLOR_PROGRESS_BG);
                g2.fillRoundRect(0, 0, w, h, arc, arc);

                // Filled portion
                int filled = (int) ((double) progressBar.getValue()
                        / progressBar.getMaximum() * w);
                if (filled > 0) {
                    g2.setColor(progressBar.getForeground());
                    g2.fillRoundRect(0, 0, filled, h, arc, arc);
                }
                g2.dispose();
            }
        });

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 8, 4, 8);
        card.add(progressBar, gbc);

        add(card, BorderLayout.CENTER);
    }

    // -------------------------
    // Public Update Methods
    // -------------------------

    /**
     * Updates all attempt counters and the progress bar to reflect
     * the current game state.
     *
     * @param used    Number of attempts the player has used
     * @param total   Total attempts allowed for this difficulty
     */
    public void update(int used, int total) {
        int remaining = total - used;

        usedLabel.setText(String.valueOf(used));
        remainingLabel.setText(String.valueOf(remaining));

        // Update progress bar range and value
        progressBar.setMaximum(total);
        progressBar.setValue(remaining); // Bar shows remaining, not used

        // Color shifts based on how many are left
        if (remaining > total / 2) {
            progressBar.setForeground(Utils.COLOR_PROGRESS);         // Blue — plenty left
            remainingLabel.setForeground(Utils.COLOR_ACCENT);
        } else if (remaining > 1) {
            progressBar.setForeground(new Color(230, 160, 20));       // Amber — getting low
            remainingLabel.setForeground(new Color(200, 110, 10));
        } else {
            progressBar.setForeground(Utils.COLOR_ERROR);             // Red — last attempt!
            remainingLabel.setForeground(Utils.COLOR_ERROR);
        }

        revalidate();
        repaint();
    }

    /**
     * Resets the panel to its initial state (all attempts remaining).
     * Called at the start of each new round.
     *
     * @param maxAttempts Total attempts for the new round's difficulty
     */
    public void reset(int maxAttempts) {
        update(0, maxAttempts);
    }
}
