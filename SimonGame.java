
// import java.util.ArrayList;
// import java.util.Random;

// public class SimonGame {

//     private ArrayList<String> colors = new ArrayList<String>();
//     private Random random = new Random();

//     private int playerIndex = 0;

//     // Adds a random color to the sequence
//     public void randColor() {

//         int colorIndex = random.nextInt(4);

//         if (colorIndex == 0) {
//             colors.add("yellow");
//         }
//         else if (colorIndex == 1) {
//             colors.add("blue");
//         }
//         else if (colorIndex == 2) {
//             colors.add("red");
//         }
//         else {
//             colors.add("green");
//         }
//     }

//     // Checks if the player's move is correct
//     public boolean checkPlayerMove(String playerColor) {

//         boolean correct = false;

//         for (int i = 0; i < colors.size(); i++) {

//             if (i == playerIndex) {

//                 if (colors.get(i).equals(playerColor)) {
//                     correct = true;
//                 }

//             }

//         }

//         if (correct) {
//             playerIndex++;
//         }

//         return correct;
//     }

//     // Checks if the player finished the sequence
//     public boolean finishedRound() {
//         return playerIndex == colors.size();
//     }

//     // Gets a color from the sequence
//     public String getColor(int index) {
//         return colors.get(index);
//     }

//     // Gets the sequence size
//     public int getSize() {
//         return colors.size();
//     }

//     // Resets the player's position
//     public void resetPlayerIndex() {
//         playerIndex = 0;
//     }

//     // Resets the entire game
//     public void resetGame() {
//         colors.clear();
//         playerIndex = 0;
//     }
// }

import java.util.ArrayList;

public class SimonGame {

    ArrayList<String> colors = new ArrayList<String>();

    // Add a random color to the sequence
    public void randColor() {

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

    // Get a color from the sequence
    public String getColor(int index) {
        return colors.get(index);
    }

    // Get the length of the sequence
    public int getLength() {
        return colors.size();
    }

  public boolean orderCheck(ArrayList<String> userColors) {

    for (int i = 0; i < userColors.size(); i++) {

        if (!colors.get(i).equals(userColors.get(i))) {
            return false;
        }
    }

    return true;
}
}
