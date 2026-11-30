import javax.swing.*;
import java.awt.*;

public class simon extends JFrame {

    JButton redButton;
    JButton blueButton;
    JButton greenButton;
    JButton yellowButton;

    public simon() {
        setTitle("Simon Says");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("SIMON SAYS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 10, 10));

        redButton = new JButton("RED");
        blueButton = new JButton("BLUE");
        greenButton = new JButton("GREEN");
        yellowButton = new JButton("YELLOW");

        redButton.setBackground(Color.RED);
        blueButton.setBackground(Color.BLUE);
        greenButton.setBackground(Color.GREEN);
        yellowButton.setBackground(Color.YELLOW);

        redButton.setForeground(Color.WHITE);
        blueButton.setForeground(Color.WHITE);
        greenButton.setForeground(Color.BLACK);
        yellowButton.setForeground(Color.BLACK);

        redButton.setFont(new Font("Arial", Font.BOLD, 20));
        blueButton.setFont(new Font("Arial", Font.BOLD, 20));
        greenButton.setFont(new Font("Arial", Font.BOLD, 20));
        yellowButton.setFont(new Font("Arial", Font.BOLD, 20));

        buttonPanel.add(redButton);
        buttonPanel.add(blueButton);
        buttonPanel.add(greenButton);
        buttonPanel.add(yellowButton);

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}