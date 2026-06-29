package numbergame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

/**
 * SummaryDialog.java
 * ------------------
 * A modal JDialog that displays the complete game history in a table
 * and a summary of all statistics at the bottom.
 *
 * Opened when the user clicks "History" or at session end.
 * The table shows: Round | Difficulty | Secret Number | Attempts Used | Outcome
 *
 * Author: Abhi
 * Project: OIBSIP Java Internship — Task 2
 */
public class SummaryDialog extends JDialog {

    // -------------------------
    // Constructor
    // -------------------------

    /**
     * Creates and immediately shows the summary dialog.
     *
     * @param parent The parent JFrame (used to center the dialog)
     * @param stats  The GameStats object with all round history
     */
    public SummaryDialog(JFrame parent, GameStats stats) {
        super(parent, "Game History & Statistics", true); // true = modal
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(580, 480);
        setLocationRelativeTo(parent);
        setResizable(false);

        // ---- Root panel ----
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Utils.COLOR_BG);

        // ---- Dialog Header ----
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Utils.COLOR_ACCENT);
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel titleLabel = new JLabel("Game History");
        titleLabel.setFont(Utils.FONT_TITLE);
        titleLabel.setForeground(Color.WHITE);

        JLabel subLabel = new JLabel("All rounds from this session");
        subLabel.setFont(Utils.FONT_BODY);
        subLabel.setForeground(new Color(210, 230, 255));

        JPanel headerText = new JPanel();
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));
        headerText.setOpaque(false);
        headerText.add(titleLabel);
        headerText.add(subLabel);
        header.add(headerText, BorderLayout.WEST);
        root.add(header, BorderLayout.NORTH);

        // ---- Content Area ----
        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setBackground(Utils.COLOR_BG);
        content.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // ---- Round History Table ----
        String[] columns = {"Round", "Difficulty", "Secret No.", "Attempts Used", "Outcome"};

        List<RoundResult> history = stats.getRoundHistory();
        Object[][] data = new Object[history.size()][5];

        for (int i = 0; i < history.size(); i++) {
            RoundResult r = history.get(i);
            data[i][0] = "Round " + r.getRoundNumber();
            data[i][1] = r.getDifficulty().getLabel();
            data[i][2] = r.getSecretNumber();
            data[i][3] = r.getAttemptsUsed() + " / " + r.getDifficulty().getMaxAttempts();
            data[i][4] = r.getOutcomeLabel();
        }

        // Non-editable table model
        DefaultTableModel tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Read-only table
            }
        };

        JTable table = new JTable(tableModel);
        table.setFont(Utils.FONT_BODY);
        table.setRowHeight(28);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setBackground(Color.WHITE);
        table.setGridColor(Utils.COLOR_BORDER);
        table.setSelectionBackground(new Color(210, 228, 255));
        table.setSelectionForeground(Utils.COLOR_TEXT);
        table.setFillsViewportHeight(true);

        // Style the header
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(Utils.FONT_HEADING);
        tableHeader.setBackground(new Color(235, 242, 255));
        tableHeader.setForeground(Utils.COLOR_TEXT);
        tableHeader.setReorderingAllowed(false);

        // Center all cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int col = 0; col < table.getColumnCount(); col++) {
            table.getColumnModel().getColumn(col).setCellRenderer(centerRenderer);
        }

        // Color Outcome column: green = Won, red = Lost
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, col);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setFont(Utils.FONT_BODY_BOLD);
                String text = value != null ? value.toString() : "";
                if (text.startsWith("Won")) {
                    lbl.setForeground(Utils.COLOR_SUCCESS);
                } else {
                    lbl.setForeground(Utils.COLOR_ERROR);
                }
                return lbl;
            }
        });

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(Utils.COLOR_BORDER, 1, true));

        if (history.isEmpty()) {
            JLabel noData = new JLabel("No rounds played yet.", SwingConstants.CENTER);
            noData.setFont(Utils.FONT_BODY);
            noData.setForeground(Utils.COLOR_LABEL);
            content.add(noData, BorderLayout.CENTER);
        } else {
            content.add(tableScroll, BorderLayout.CENTER);
        }

        // ---- Summary Stats Bar ----
        JPanel statsBar = Utils.createCard(new GridLayout(1, 5, 10, 0));

        addSummaryItem(statsBar, "Played",       String.valueOf(stats.getGamesPlayed()));
        addSummaryItem(statsBar, "Won",          String.valueOf(stats.getGamesWon()));
        addSummaryItem(statsBar, "Lost",         String.valueOf(stats.getGamesLost()));
        addSummaryItem(statsBar, "Win Rate",
                stats.getGamesPlayed() > 0
                        ? String.format("%.1f%%", stats.getWinPercentage()) : "—");
        addSummaryItem(statsBar, "Best Score",
                stats.getBestScore() > 0
                        ? stats.getBestScore() + " att." : "—");

        content.add(statsBar, BorderLayout.SOUTH);
        root.add(content, BorderLayout.CENTER);

        // ---- Close Button ----
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        btnPanel.setBackground(Utils.COLOR_BG);
        JButton closeBtn = Utils.createPrimaryButton("Close", 110);
        closeBtn.addActionListener(e -> dispose());
        btnPanel.add(closeBtn);
        root.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(root);
    }

    // -------------------------
    // Helper
    // -------------------------

    /**
     * Adds a single labelled statistic to the summary bar.
     *
     * @param panel The container panel
     * @param title The stat name
     * @param value The stat value
     */
    private void addSummaryItem(JPanel panel, String title, String value) {
        JPanel item = new JPanel();
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        valueLabel.setForeground(Utils.COLOR_ACCENT);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel(title);
        nameLabel.setFont(Utils.FONT_BODY);
        nameLabel.setForeground(Utils.COLOR_LABEL);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        item.add(valueLabel);
        item.add(nameLabel);
        panel.add(item);
    }
}
