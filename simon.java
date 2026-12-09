import java.util.Timer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.TimerTask;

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
        round();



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
        // while (userColors.size() <= colors.size()){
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
            
            if (userColors.size() == colors.size()) {
                if (orderCheck()) {
                    userColors.clear();
                    randColor();
                    displayColor();
            }
            else {
                System.out.println("You lost! Score: " + score());
        }
    }
            // int index = userColors.size() - 1;

            // if (!userColors.get(index).equals(colors.get(index))) {
            //     System.out.println("You lost! Score: " + score());
            //     return;
            // }

            // if (userColors.size() == colors.size()) {
            //     userColors.clear();
            //     round();
            // }
        }
    

    public void waitABeat(int ms){
        try {
            Thread.sleep(ms);
        } catch(Exception e){

        }
    }

    public void displayColor(){
        for (int i = 0; i < colors.size(); i++){
            if (colors.get(i) == "yellow"){
                yellowButton.setBackground(Color.BLACK);
                this.waitABeat(1000);
                yellowButton.setBackground(Color.YELLOW);
                this.waitABeat(500); 
            }

            if (colors.get(i) == "blue"){
                blueButton.setBackground(Color.BLACK);
                this.waitABeat(1000);
                blueButton.setBackground(Color.BLUE);
                this.waitABeat(500); 
            }

            if (colors.get(i) == "red"){
                redButton.setBackground(Color.BLACK);
                this.waitABeat(1000);
                redButton.setBackground(Color.RED);
                this.waitABeat(500); 
            }

            if (colors.get(i) == "green"){
                greenButton.setBackground(Color.BLACK);
                this.waitABeat(1000);
                greenButton.setBackground(Color.green);
                this.waitABeat(500); 
            }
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
        return colors.size() - 1;
    }


    public void round(){
        // Timer timer = new Timer();

        // TimerTask task = new TimerTask() {
        //     int count = colors.size();

        //     @Override
        //     public void run() {
        //         if (count > 0) {
                    
        //             System.out.println("Countdown: " + count);
        //             count--;
        //         } else {
        //             System.out.println("Done!");
        //             timer.cancel(); // Stops the timer and terminates its thread
        //         }
        //     }
        // };

        // Schedule task: 0ms initial delay, repeat every 1000ms (1 second)
        // timer.scheduleAtFixedRate(task, 1000, 1000);
        int time = score() + 1;
        randColor();
        displayColor();
        this.waitABeat(time * 1000);
        orderCheck(); 
        while (orderCheck() == true){
            time = score() + 1;
            randColor();
            displayColor();
            this.waitABeat(time * 1000);
            userColors.clear();
        }
        // boolean wrong = false;
        // while(wrong == false){
        //     time = score() + 1;
        //     randColor();
        //     displayColor();
        //     this.waitABeat(time * 1000);
        //     System.out.println(userColors);
        //     if(orderCheck() == false){
        //         wrong = true;
        //     }
        //     userColors.clear();

        // }
        
        System.out.println("You lost. Score: " + score());

    }

}


