package numbergame;

import javax.swing.*;

/**
 * Main.java
 * ---------
 * Entry point for the Number Guessing Game.
 *
 * This class has one job: launch the Swing application on the
 * Event Dispatch Thread (EDT) — which is the correct way to start
 * any Swing-based GUI in Java.
 *
 * Never create Swing components outside the EDT; it can cause
 * hard-to-debug threading issues.
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 *
 * How to compile and run:
 *   javac -d out src/numbergame/*.java
 *   java  -cp out numbergame.Main
 */
public class Main {

    public static void main(String[] args) {

        // Use system Look & Feel for a more native feel on Windows/macOS/Linux
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // If system L&F fails, Swing will use its default Metal L&F — that's fine
            System.err.println("Could not load system look-and-feel: " + e.getMessage());
        }

        // Launch the window on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new GameUI());
    }
}
