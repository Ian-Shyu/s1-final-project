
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
