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

    public void addNextDirection(Direction dir_from_origin,
                                  Direction next_dir) {
        if (rules.containsKey(dir_from_origin)) {
            rules.get(dir_from_origin).add(next_dir);
        } else {
            ArrayList<Direction> dir_array = new ArrayList<>();
            dir_array.add(next_dir);

            rules.put(dir_from_origin, dir_array);
        }
    }

    public ArrayList<Direction> getNextDirections(Direction dir_from_origin) {
        return (rules.get(dir_from_origin) == null? new ArrayList<>() :
                rules.get(dir_from_origin));
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
