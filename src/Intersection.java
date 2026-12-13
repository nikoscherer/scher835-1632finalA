import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class to describe an intersection point in the maze
 */
public class Intersection {
    private int row;
    private int col;

    private HashMap<Direction, ArrayList<Direction>> rules;

    public Intersection(int row, int col) {
        this.row = row;
        this.col = col;

        rules = new HashMap<>();
    }

    public ArrayList<Direction> getNextDirections(Direction dir_to_origin) {
        return rules.get(dir_to_origin);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
