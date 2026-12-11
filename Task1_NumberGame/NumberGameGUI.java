
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

public class NumberGameGUI extends JFrame {

    // Game variables
    private int randomNumber;
    private int attempts;
    private int score = 0;

    private final int MAX_ATTEMPTS = 7;

    private final Random random = new Random();

    // GUI components
    private JTextField guessField;
    private JLabel messageLabel;
    private JLabel attemptsLabel;
    private JLabel scoreLabel;
    private JButton guessButton;

    // Theme colors
    private final Color PURPLE = new Color(118, 81, 213);
    private final Color DARK_PURPLE = new Color(94, 60, 187);
    private final Color BACKGROUND = new Color(247, 244, 255);
    private final Color GREEN = new Color(37, 168, 120);
    private final Color RED = new Color(220, 75, 95);

    public NumberGameGUI() {

        setTitle("Number Guessing Game");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createDashboard();
        startNewGame();

        setVisible(true);
    }

    // Create dashboard
    private void createDashboard() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        // HEADER
        JLabel title = new JLabel(
            "NUMBER GUESSING GAME",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(PURPLE);

        JLabel subtitle = new JLabel(
            "Test your luck and find the hidden number!",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setOpaque(false);

        header.add(title);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        // GAME CARD
        JPanel gameCard = new JPanel(new GridBagLayout());
        gameCard.setBackground(Color.WHITE);
        gameCard.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(8, 10, 8, 10);

        JLabel instruction = new JLabel(
            "I'm thinking of a number between 1 and 100",
            SwingConstants.CENTER
        );

        instruction.setFont(new Font("Segoe UI", Font.BOLD, 17));

        gbc.gridy = 0;
        gbc.weighty = 0;
        gameCard.add(instruction, gbc);

        JLabel enterLabel = new JLabel(
            "Enter your guess",
            SwingConstants.CENTER
        );

        enterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        enterLabel.setForeground(Color.GRAY);

        gbc.gridy = 1;
        gameCard.add(enterLabel, gbc);

        guessField = new JTextField();

        guessField.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setPreferredSize(new Dimension(250, 45));

        gbc.gridy = 2;
        gameCard.add(guessField, gbc);

        guessButton = new JButton("CHECK GUESS");

        guessButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        guessButton.setBackground(PURPLE);
        guessButton.setForeground(Color.WHITE);
        guessButton.setFocusPainted(false);
        guessButton.setPreferredSize(new Dimension(220, 45));
        guessButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = 3;
        gameCard.add(guessButton, gbc);

        // MESSAGE LABEL
        messageLabel = new JLabel(
            "Make your first guess!",
            SwingConstants.CENTER
        );

        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        messageLabel.setForeground(PURPLE);
        messageLabel.setOpaque(true);
        messageLabel.setBackground(new Color(240, 235, 255));
        messageLabel.setPreferredSize(new Dimension(450, 50));

        gbc.gridy = 4;
        gbc.insets = new Insets(15, 10, 5, 10);
        gameCard.add(messageLabel, gbc);

        mainPanel.add(gameCard, BorderLayout.CENTER);

        // BOTTOM SECTION
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 15));
        bottomPanel.setOpaque(false);

        // STATISTICS
        JPanel statistics = new JPanel(new GridLayout(1, 2, 15, 0));
        statistics.setOpaque(false);

        attemptsLabel = new JLabel("0 / 7", SwingConstants.CENTER);
        scoreLabel = new JLabel("0", SwingConstants.CENTER);

        statistics.add(
            createStatCard("ATTEMPTS USED", attemptsLabel)
        );

        statistics.add(
            createStatCard("YOUR SCORE", scoreLabel)
        );

        bottomPanel.add(statistics, BorderLayout.NORTH);

        // RESTART BUTTON
        JButton restartButton = new JButton("PLAY AGAIN");

        restartButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        restartButton.setBackground(DARK_PURPLE);
        restartButton.setForeground(Color.WHITE);
        restartButton.setFocusPainted(false);
        restartButton.setPreferredSize(new Dimension(180, 45));
        restartButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel restartPanel = new JPanel();
        restartPanel.setOpaque(false);
        restartPanel.add(restartButton);

        bottomPanel.add(restartPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // BUTTON ACTIONS
        guessButton.addActionListener(e -> checkGuess());

        guessField.addActionListener(e -> checkGuess());

        restartButton.addActionListener(e -> startNewGame());
    }

    // Create statistics cards
    private JPanel createStatCard(String title, JLabel value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));

        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(12, 10, 12, 10));

        JLabel heading = new JLabel(
            title,
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Segoe UI", Font.BOLD, 12));
        heading.setForeground(Color.GRAY);

        value.setFont(new Font("Segoe UI", Font.BOLD, 24));
        value.setForeground(PURPLE);

        card.add(heading);
        card.add(value);

        return card;
    }

    // Start or restart game
    private void startNewGame() {

        randomNumber = random.nextInt(100) + 1;

        attempts = 0;

        guessField.setText("");

        messageLabel.setText("Make your first guess!");
        messageLabel.setForeground(PURPLE);

        attemptsLabel.setText("0 / 7");
        scoreLabel.setText(String.valueOf(score));

        guessField.setEnabled(true);
        guessButton.setEnabled(true);

        guessField.requestFocusInWindow();
    }

    // Check user's guess
    private void checkGuess() {

        String input = guessField.getText().trim();

        if (input.isEmpty()) {

            showMessage("Please enter a number!", RED);
            return;
        }

        int guess;

        try {

            guess = Integer.parseInt(input);

        } catch (NumberFormatException e) {

            showMessage("Enter a valid whole number!", RED);
            return;
        }

        if (guess < 1 || guess > 100) {

            showMessage("Enter a number between 1 and 100!", RED);
            return;
        }

        attempts++;

        if (guess == randomNumber) {

            int earnedPoints =
                (MAX_ATTEMPTS - attempts + 1) * 10;

            score += earnedPoints;

            showMessage(
                "CORRECT! You earned " + earnedPoints + " points!",
                GREEN
            );

            endGame();

        } else if (guess < randomNumber) {

            showMessage(
                "Too Low! Try a Higher Number.",
                RED
            );

        } else {

            showMessage(
                "Too High! Try a Lower Number.",
                RED
            );
        }

        attemptsLabel.setText(
            attempts + " / " + MAX_ATTEMPTS
        );

        scoreLabel.setText(String.valueOf(score));

        if (guess == randomNumber) {

            JOptionPane.showMessageDialog(
                this,
                "Congratulations! You won!\n"
                + "Correct Number: " + randomNumber
                + "\nAttempts Used: " + attempts
            );

            endGame();

        } else if (attempts >= MAX_ATTEMPTS) {

            showMessage(
                "GAME OVER! The number was " + randomNumber,
                RED
            );

            JOptionPane.showMessageDialog(
                this,
                "Game Over!\n"
                + "The correct number was: " + randomNumber
            );

            endGame();
        }

        guessField.setText("");
    }

    // Display messages
    private void showMessage(String message, Color color) {

        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }

    // End current game
    private void endGame() {

        guessField.setEnabled(false);
        guessButton.setEnabled(false);
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new NumberGameGUI();
        });
    }
}
