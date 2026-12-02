import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class simon extends JFrame implements ActionListener{
    private JButton yellowButton;
    private JButton blueButton;
    private JButton redButton;
    private JButton greenButton;

    private JLabel title;
    private JLabel scoreLabel;

    public simon() {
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

        //Add ActiionListeners
        yellowButton.addActionListener(this);
        blueButton.addActionListener(this);
        redButton.addActionListener(this);
        greenButton.addActionListener(this);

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
    

    ArrayList<String> colors = new ArrayList<String>();
    ArrayList<String> userColors = new ArrayList<String>();

    public void randColor(){
        int colorIndex = (int)(Math.random() * 4) + 1;    
    
        if (colorIndex == 1) {
            colors.add("yellow");
        }
        else if (colorIndex == 2) {
            colors.add("blue");
        }
        else if (colorIndex == 3) {
            colors.add("red");
        }
        else if (colorIndex == 4) {
            colors.add("green");
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == yellowButton) {
            userColors.add("yellow");
        }
        else if (e.getSource() == blueButton) {
            userColors.add("blue");
        }
        else if (e.getSource() == redButton) {
            userColors.add("red");
        }
        else if (e.getSource() == greenButton) {
            userColors.add("green");
        }
    }


    public boolean orderCheck() {
        for (int i = 0; i < colors.size(); i++){
            if (!colors.get(i).equals(userColors.get(i))){
                return false;
            }
        }
        return true;
    }

    public int score(){
        return colors.size();
    }
}


//public class SimonGUI extends JFrame {

  

    // public SimonGUI() {

        // // Window settings
        // setTitle("Simon Says");
        // setSize(500, 600);
        // setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // setLocationRelativeTo(null);

        // // Main background
        // JPanel mainPanel = new JPanel();
        // mainPanel.setBackground(Color.DARK_GRAY);
        // mainPanel.setLayout(new BorderLayout(15, 15));

        // // Title
        // title = new JLabel("SIMON SAYS", SwingConstants.CENTER);
        // title.setFont(new Font("Arial", Font.BOLD, 35));
        // title.setForeground(Color.WHITE);

        // mainPanel.add(title, BorderLayout.NORTH);

        // // Button panel
        // JPanel buttonPanel = new JPanel();
        // buttonPanel.setLayout(new GridLayout(2, 2, 15, 15));
        // buttonPanel.setBackground(Color.DARK_GRAY);

        // // Four game buttons
        // yellowButton = new JButton("YELLOW");
        // blueButton = new JButton("BLUE");
        // redButton = new JButton("RED");
        // greenButton = new JButton("GREEN");

        // // Button colors
        // yellowButton.setBackground(Color.YELLOW);
        // blueButton.setBackground(Color.BLUE);
        // redButton.setBackground(Color.RED);
        // greenButton.setBackground(Color.GREEN);

        // // Button fonts
        // JButton[] buttons = {
        //     yellowButton, blueButton, redButton, greenButton
        // };

        // for (JButton button : buttons) {
        //     button.setFont(new Font("Arial", Font.BOLD, 18));
        //     button.setFocusPainted(false);
        //     button.setOpaque(true);
        // }

        // // Add buttons to panel
        // buttonPanel.add(yellowButton);
        // buttonPanel.add(blueButton);
        // buttonPanel.add(redButton);
        // buttonPanel.add(greenButton);

        // mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // // Score display
        // scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        // scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        // scoreLabel.setForeground(Color.WHITE);

        // mainPanel.add(scoreLabel, BorderLayout.SOUTH);

        // add(mainPanel);

        // setVisible(true);
    