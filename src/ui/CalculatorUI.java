
package ui;

import calculator.ExpressionParser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class CalculatorUI extends JFrame {

    // ================= COLORS =================

    private final Color BACKGROUND = new Color(18, 22, 34);
    private final Color PANEL = new Color(27, 33, 49);
    private final Color BUTTON = new Color(39, 47, 66);
    private final Color SCIENTIFIC = new Color(52, 57, 83);
    private final Color PURPLE = new Color(126, 87, 245);
    private final Color TEXT = new Color(245, 246, 255);
    private final Color MUTED = new Color(155, 165, 185);
    private final Color DANGER = new Color(145, 57, 80);
    private final Color HOVER = new Color(75, 82, 112);

    // ================= COMPONENTS =================

    private JTextField display;
    private JTextArea historyArea;
    private JLabel modeLabel;
    private JLabel statusLabel;

    // ================= CALCULATOR DATA =================

    private final ExpressionParser parser = new ExpressionParser();

    private final ArrayList<String> history = new ArrayList<>();

    private boolean degrees = true;
    private boolean newInput = false;

    private double lastAnswer = 0;

    private final DecimalFormat formatter =
            new DecimalFormat("0.##########");

    // ================= CONSTRUCTOR =================

    public CalculatorUI() {

        setTitle("Nova Scientific Calculator");

        setSize(1050, 740);
        setMinimumSize(new Dimension(850, 650));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBackground(BACKGROUND);

        mainPanel.setBorder(
                new EmptyBorder(22, 22, 22, 22)
        );

        mainPanel.add(createHeader(), BorderLayout.NORTH);

        mainPanel.add(
                createCalculatorPanel(),
                BorderLayout.CENTER
        );

        mainPanel.add(
                createHistoryPanel(),
                BorderLayout.EAST
        );

        add(mainPanel);

        setupKeyboard();

        setVisible(true);
    }

    // ================= CUSTOM ROUNDED BUTTON =================

    private class RoundedButton extends JButton {

        public RoundedButton(String text) {
            super(text);

            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Draw custom button background

            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    18,
                    18
            );

            g2.dispose();

            // Draw button text

            super.paintComponent(g);
        }
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(BACKGROUND);

        JLabel title = new JLabel("NOVA");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "  SCIENTIFIC CALCULATOR"
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        subtitle.setForeground(MUTED);

        JPanel heading = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        heading.setBackground(BACKGROUND);

        heading.add(title);
        heading.add(subtitle);

        JButton historyButton =
                new RoundedButton("CLEAR HISTORY");

        styleButton(historyButton, false);

        historyButton.addActionListener(e -> {

            history.clear();

            historyArea.setText("");

            statusLabel.setText("History cleared");
        });

        panel.add(heading, BorderLayout.WEST);

        panel.add(historyButton, BorderLayout.EAST);

        return panel;
    }

    // ================= MAIN CALCULATOR PANEL =================

    private JPanel createCalculatorPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(12, 15)
        );

        panel.setBackground(BACKGROUND);

        panel.add(
                createDisplayPanel(),
                BorderLayout.NORTH
        );

        panel.add(
                createButtonPanel(),
                BorderLayout.CENTER
        );

        return panel;
    }

    // ================= DISPLAY =================

    private JPanel createDisplayPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(8, 10)
        );

        panel.setBackground(PANEL);

        panel.setBorder(
                new EmptyBorder(18, 20, 18, 20)
        );

        JPanel top = new JPanel(new BorderLayout());

        top.setBackground(PANEL);

        JLabel label = new JLabel("CALCULATION");

        label.setForeground(MUTED);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        modeLabel = new JLabel("DEG MODE");

        modeLabel.setForeground(PURPLE);

        modeLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        top.add(label, BorderLayout.WEST);

        top.add(modeLabel, BorderLayout.EAST);

        display = new JTextField("0");

        display.setFont(
                new Font("Segoe UI", Font.PLAIN, 36)
        );

        display.setForeground(TEXT);

        display.setBackground(PANEL);

        display.setCaretColor(PURPLE);

        display.setHorizontalAlignment(
                JTextField.RIGHT
        );

        display.setBorder(null);

        statusLabel = new JLabel("Ready");

        statusLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        statusLabel.setForeground(MUTED);

        panel.add(top, BorderLayout.NORTH);

        panel.add(display, BorderLayout.CENTER);

        panel.add(statusLabel, BorderLayout.SOUTH);

        return panel;
    }

    // ================= BUTTON PANEL =================

    private JPanel createButtonPanel() {

        String[][] keys = {

                {"sin", "cos", "tan", "asin", "acos", "atan"},

                {"log", "ln", "sqrt", "abs", "exp", "!"},

                {"(", ")", "π", "e", "x²", "xʸ"},

                {"7", "8", "9", "÷", "AC", "DEL"},

                {"4", "5", "6", "×", "%", "Ans"},

                {"1", "2", "3", "−", "+", "="},

                {"0", ".", "DEG/RAD", "", "", ""}
        };

        JPanel grid = new JPanel(
                new GridLayout(7, 6, 10, 10)
        );

        grid.setBackground(BACKGROUND);

        for (String[] row : keys) {

            for (String key : row) {

                if (key.isEmpty()) {

                    grid.add(new JLabel());

                    continue;
                }

                JButton button = new RoundedButton(key);

                styleButton(button, true);

                button.addActionListener(
                        e -> handleInput(key)
                );

                grid.add(button);
            }
        }

        return grid;
    }

    // ================= BUTTON STYLING =================

    private void styleButton(
            JButton button,
            boolean calculatorButton
    ) {

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        calculatorButton ? 15 : 11
                )
        );

        button.setForeground(TEXT);

        button.setBackground(BUTTON);

        button.setBorder(
                new EmptyBorder(12, 5, 12, 5)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setOpaque(false);

        button.setContentAreaFilled(false);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        String key = button.getText();

        Color normalColor = BUTTON;

        if (key.equals("=")) {

            normalColor = PURPLE;

            button.setFont(
                    new Font("Segoe UI", Font.BOLD, 19)
            );

        } else if (
                key.equals("AC") ||
                key.equals("DEL")
        ) {

            normalColor = DANGER;

        } else if (
                key.equals("sin") ||
                key.equals("cos") ||
                key.equals("tan") ||
                key.equals("asin") ||
                key.equals("acos") ||
                key.equals("atan") ||
                key.equals("log") ||
                key.equals("ln") ||
                key.equals("sqrt") ||
                key.equals("abs") ||
                key.equals("exp") ||
                key.equals("!")
        ) {

            normalColor = SCIENTIFIC;

        } else if (key.equals("DEG/RAD")) {

            normalColor = new Color(75, 65, 115);
        }

        button.setBackground(normalColor);

        if (calculatorButton) {

            final Color originalColor = normalColor;

            button.addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {

                    if (!key.equals("=")) {

                        button.setBackground(HOVER);
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {

                    button.setBackground(originalColor);
                }
            });
        }
    }

    // ================= HISTORY PANEL =================

    private JPanel createHistoryPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 12)
        );

        panel.setPreferredSize(
                new Dimension(240, 0)
        );

        panel.setBackground(PANEL);

        panel.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        JLabel title = new JLabel("HISTORY");

        title.setForeground(TEXT);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        historyArea = new JTextArea();

        historyArea.setEditable(false);

        historyArea.setFont(
                new Font("Consolas", Font.PLAIN, 12)
        );

        historyArea.setForeground(TEXT);

        historyArea.setBackground(PANEL);

        historyArea.setCaretColor(PURPLE);

        historyArea.setLineWrap(true);

        historyArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(historyArea);

        scrollPane.setBorder(null);

        scrollPane.getViewport().setBackground(PANEL);

        JLabel footer = new JLabel(
                "Your recent calculations"
        );

        footer.setForeground(MUTED);

        footer.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );

        panel.add(title, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    // ================= INPUT HANDLING =================

    private void handleInput(String key) {

        String current = display.getText();

        switch (key) {

            case "AC":

                display.setText("0");

                statusLabel.setText("Cleared");

                newInput = false;

                break;

            case "DEL":

                if (newInput) {

                    display.setText("0");

                    newInput = false;

                } else if (current.length() > 1) {

                    display.setText(
                            current.substring(
                                    0,
                                    current.length() - 1
                            )
                    );

                } else {

                    display.setText("0");
                }

                break;

            case "=":

                calculate();

                break;

            case "DEG/RAD":

                degrees = !degrees;

                modeLabel.setText(
                        degrees ? "DEG MODE" : "RAD MODE"
                );

                statusLabel.setText(
                        "Angle mode changed"
                );

                break;

            case "Ans":

                append(formatter.format(lastAnswer));

                break;

            case "π":

                append("pi");

                break;

            case "x²":

                append("^2");

                break;

            case "xʸ":

                append("^");

                break;

            case "sqrt":
            case "sin":
            case "cos":
            case "tan":
            case "asin":
            case "acos":
            case "atan":
            case "log":
            case "ln":
            case "abs":
            case "exp":

                append(key + "(");

                break;

            default:

                append(key);

                break;
        }
    }

    // ================= APPEND INPUT =================

    private void append(String value) {

        String current = display.getText();

        if (newInput) {

            if (current.equals("Error")) {

                display.setText("0");

                current = "0";
            }

            if (
                    value.length() == 1 &&
                    "0123456789.".contains(value)
            ) {

                display.setText(value);

            } else {

                display.setText(current + value);
            }

            newInput = false;

            return;
        }

        if (
                current.equals("0") &&
                value.length() == 1 &&
                "0123456789.".contains(value)
        ) {

            display.setText(value);

        } else {

            display.setText(current + value);
        }

        statusLabel.setText("Entering expression");
    }

    // ================= CALCULATION =================

    private void calculate() {

        String expression = display.getText().trim();

        if (expression.isEmpty() || expression.equals("Error")) {
            return;
        }

        try {

            double result = parser.evaluate(
                    expression,
                    degrees
            );

            lastAnswer = result;

            String formatted = formatter.format(result);

            history.add(
                    expression + " = " + formatted
            );

            updateHistory();

            display.setText(formatted);

            statusLabel.setText(
                    "Calculation successful"
            );

            newInput = true;

        } catch (Exception ex) {

            display.setText("Error");

            statusLabel.setText(
                    ex.getMessage() == null
                            ? "Invalid expression"
                            : ex.getMessage()
            );

            newInput = true;
        }
    }

    // ================= UPDATE HISTORY =================

    private void updateHistory() {

        StringBuilder recent = new StringBuilder();

        for (
                int i = history.size() - 1;
                i >= 0;
                i--
        ) {

            recent.append(history.get(i));

            recent.append("\n\n");
        }

        historyArea.setText(recent.toString());
    }

    // ================= KEYBOARD SUPPORT =================

    private void setupKeyboard() {

        display.addActionListener(e -> calculate());

        display.getInputMap().put(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ESCAPE,
                        0
                ),
                "clear"
        );

        display.getActionMap().put(
                "clear",
                new AbstractAction() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        handleInput("AC");
                    }
                }
        );
    }
}
