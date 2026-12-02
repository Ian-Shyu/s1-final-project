
import javax.swing.*;
import java.awt.*;

public class SimonGUI extends JFrame {

    private JButton yellowButton;
    private JButton blueButton;
    private JButton redButton;
    private JButton greenButton;

    private JLabel title;
    private JLabel scoreLabel;

    public SimonGUI() {

        // Window settings
        setTitle("Simon Says");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main background
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.DARK_GRAY);
        mainPanel.setLayout(new BorderLayout(15, 15));

        // Title
        title = new JLabel("SIMON SAYS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 35));
        title.setForeground(Color.WHITE);

        mainPanel.add(title, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 15, 15));
        buttonPanel.setBackground(Color.DARK_GRAY);

        // Four game buttons
        yellowButton = new JButton("YELLOW");
        blueButton = new JButton("BLUE");
        redButton = new JButton("RED");
        greenButton = new JButton("GREEN");

        // Button colors
        yellowButton.setBackground(Color.YELLOW);
        blueButton.setBackground(Color.BLUE);
        redButton.setBackground(Color.RED);
        greenButton.setBackground(Color.GREEN);

        // Button fonts
        JButton[] buttons = {
            yellowButton, blueButton, redButton, greenButton
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setOpaque(true);
        }

        // Add buttons to panel
        buttonPanel.add(yellowButton);
        buttonPanel.add(blueButton);
        buttonPanel.add(redButton);
        buttonPanel.add(greenButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Score display
        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(Color.WHITE);

        mainPanel.add(scoreLabel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new SimonGUI();
    }
}
