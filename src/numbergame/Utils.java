package numbergame;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Utils.java
 * ----------
 * A utility class with shared constants and helper methods used across
 * the entire UI layer. Centralising colors, fonts, and button creation
 * here prevents duplication and makes theme changes easy.
 *
 * Key responsibilities:
 *   - Color palette constants
 *   - Font constants
 *   - Factory method for styled buttons
 *   - Factory method for card-style panels
 *   - Input validation logic
 *   - Sound helper
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class Utils {

    // =========================================================
    // COLOR PALETTE
    // Soft blue + white + light grey — clean student project look
    // =========================================================

    /** Main window background — very light blue-grey */
    public static final Color COLOR_BG = new Color(235, 242, 251);

    /** Card/panel background — pure white */
    public static final Color COLOR_PANEL = Color.WHITE;

    /** Primary accent color — medium blue */
    public static final Color COLOR_ACCENT = new Color(47, 128, 237);

    /** Darker blue used when hovering over buttons */
    public static final Color COLOR_ACCENT_HOVER = new Color(26, 109, 201);

    /** Even darker for button press */
    public static final Color COLOR_ACCENT_PRESS = new Color(15, 85, 165);

    /** Secondary "ghost" button color — muted grey-blue */
    public static final Color COLOR_SECONDARY = new Color(108, 133, 170);

    /** Main body text color */
    public static final Color COLOR_TEXT = new Color(28, 35, 54);

    /** Subtle label / caption text */
    public static final Color COLOR_LABEL = new Color(100, 110, 135);

    /** Success green — used for "Correct!" feedback */
    public static final Color COLOR_SUCCESS = new Color(39, 174, 96);

    /** Error red — used for "Too High!" / "Too Low!" feedback */
    public static final Color COLOR_ERROR = new Color(231, 76, 60);

    /** Warm amber — used for hint text */
    public static final Color COLOR_HINT = new Color(230, 126, 34);

    /** Panel border color */
    public static final Color COLOR_BORDER = new Color(210, 220, 238);

    /** Progress bar fill color */
    public static final Color COLOR_PROGRESS = new Color(47, 128, 237);

    /** Progress bar track/background */
    public static final Color COLOR_PROGRESS_BG = new Color(210, 225, 245);

    // =========================================================
    // FONTS
    // Using SansSerif (maps to system default sans — Arial/Helvetica)
    // =========================================================

    /** Large title at the top of the window */
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 22);

    /** Section headings inside cards */
    public static final Font FONT_HEADING = new Font("SansSerif", Font.BOLD, 14);

    /** Regular body / label text */
    public static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 13);

    /** Bold body text — used for numbers and counts */
    public static final Font FONT_BODY_BOLD = new Font("SansSerif", Font.BOLD, 13);

    /** Large feedback message: "Too High!", "Too Low!", "Correct!" */
    public static final Font FONT_FEEDBACK = new Font("SansSerif", Font.BOLD, 17);

    /** Hint text — slightly smaller, italic feel */
    public static final Font FONT_HINT = new Font("SansSerif", Font.ITALIC, 13);

    /** Button label font */
    public static final Font FONT_BUTTON = new Font("SansSerif", Font.BOLD, 13);

    /** Range label inside the game card — "Guess between 1 and 100" */
    public static final Font FONT_RANGE = new Font("SansSerif", Font.PLAIN, 14);

    // =========================================================
    // BUTTON FACTORY
    // =========================================================

    /**
     * Creates a styled primary button with rounded corners, blue fill,
     * and smooth hover/press color transitions.
     *
     * @param text     The button label
     * @param minWidth Minimum preferred width in pixels
     * @return A fully styled JButton
     */
    public static JButton createPrimaryButton(String text, int minWidth) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                // Choose color based on button state
                Color bg;
                if (!isEnabled()) {
                    bg = new Color(180, 200, 225);
                } else if (getModel().isPressed()) {
                    bg = COLOR_ACCENT_PRESS;
                } else if (getModel().isRollover()) {
                    bg = COLOR_ACCENT_HOVER;
                } else {
                    bg = COLOR_ACCENT;
                }

                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

                // Draw the text centered
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                // No border — the rounded fill is enough
            }
        };

        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(minWidth, 38));
        btn.setOpaque(false);
        return btn;
    }

    /**
     * Creates a secondary (grey-blue outline style) button.
     * Used for less prominent actions like Reset, History, Exit.
     *
     * @param text     The button label
     * @param minWidth Minimum preferred width in pixels
     * @return A styled secondary JButton
     */
    public static JButton createSecondaryButton(String text, int minWidth) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg;
                if (!isEnabled()) {
                    bg = new Color(220, 228, 240);
                } else if (getModel().isPressed()) {
                    bg = new Color(185, 200, 225);
                } else if (getModel().isRollover()) {
                    bg = new Color(205, 218, 238);
                } else {
                    bg = new Color(225, 233, 248);
                }

                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

                // Border line
                g2.setColor(COLOR_BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);

                // Text
                g2.setColor(COLOR_SECONDARY);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                // Painted manually above
            }
        };

        btn.setFont(FONT_BUTTON);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(minWidth, 38));
        btn.setOpaque(false);
        return btn;
    }

    // =========================================================
    // PANEL FACTORY
    // =========================================================

    /**
     * Creates a white "card" panel with a subtle rounded border.
     * Used for grouping related UI elements (feedback area, attempts, etc.)
     *
     * @param layout The layout manager to use for this panel
     * @return Styled white JPanel
     */
    public static JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)
        ));
        return panel;
    }

    // =========================================================
    // INPUT VALIDATION
    // =========================================================

    /**
     * Parses and validates the player's guess input.
     * Throws IllegalArgumentException with a user-friendly message for any
     * invalid input — empty, letters, symbols, decimals, out-of-range.
     *
     * @param text       The raw string from the JTextField
     * @param difficulty The current difficulty (used for range check)
     * @return The valid integer guess
     * @throws IllegalArgumentException if the input is invalid in any way
     */
    public static int parseGuess(String text, Difficulty difficulty) {
        // --- Check 1: Empty input ---
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a number before guessing.");
        }

        String trimmed = text.trim();

        // --- Check 2: Decimal numbers ---
        if (trimmed.contains(".") || trimmed.contains(",")) {
            throw new IllegalArgumentException(
                    "Please enter a whole number only.\n"
                    + "\"" + trimmed + "\" looks like a decimal — try removing the dot."
            );
        }

        // --- Check 3: Letters or symbols ---
        // parseInt will catch most of these, but a specific message is friendlier
        for (char c : trimmed.toCharArray()) {
            if (!Character.isDigit(c) && c != '-') {
                throw new IllegalArgumentException(
                        "\"" + trimmed + "\" is not a valid number.\n"
                        + "Please enter digits only (no letters or symbols)."
                );
            }
        }

        // --- Check 4: Parse the integer ---
        int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "\"" + trimmed + "\" could not be read as a number.\n"
                    + "Please enter a whole number."
            );
        }

        // --- Check 5: Negative numbers ---
        if (value < 0) {
            throw new IllegalArgumentException(
                    "Negative numbers are not allowed.\n"
                    + "Enter a number between " + difficulty.getMinRange()
                    + " and " + difficulty.getMaxRange() + "."
            );
        }

        // --- Check 6: Out of allowed range ---
        if (value < difficulty.getMinRange() || value > difficulty.getMaxRange()) {
            throw new IllegalArgumentException(
                    "Number must be between " + difficulty.getMinRange()
                    + " and " + difficulty.getMaxRange() + ".\n"
                    + "You entered: " + value
            );
        }

        return value;
    }

    // =========================================================
    // SOUND
    // =========================================================

    /**
     * Plays the system beep sound.
     * Used on win and lose events for basic audio feedback.
     * No external libraries needed — this uses Java's built-in Toolkit.
     */
    public static void playBeep() {
        Toolkit.getDefaultToolkit().beep();
    }

    // =========================================================
    // DIALOG HELPERS
    // =========================================================

    /**
     * Shows an error dialog with a red-icon style.
     *
     * @param parent  The parent component (centers the dialog on it)
     * @param message The error message to display
     */
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent, message, "Invalid Input", JOptionPane.ERROR_MESSAGE
        );
    }

    /**
     * Shows an informational dialog.
     *
     * @param parent  The parent component
     * @param message The info message
     * @param title   The dialog title
     */
    public static void showInfo(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(
                parent, message, title, JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Private constructor — this is a utility class, never instantiate it
    private Utils() {}
}
