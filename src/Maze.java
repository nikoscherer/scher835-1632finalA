import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Maze {
    public Intersection start;
    public Intersection end;

    public Direction startDirection;

    private final Intersection[][] grid = new Intersection[10][10];

    public Maze() {

    }

    // Use BFS
    public void run() {
        Queue<State> queue = new LinkedList<>();
        Set<State> visited = new HashSet<>();

        State initial_state = new State(start,
                startDirection);
        visited.add(initial_state);
        queue.add(initial_state);
        while (!queue.isEmpty()) {
            State curr = queue.poll();

            if (curr.inter.getRow() == end.getRow() && curr.inter.getCol() == end.getCol()) {
                return; // Found
            }

            for (Direction next_dir :
                    curr.inter.getNextDirections(curr.dir)) {

            }
        }
    }

    public Intersection getOrCreateIntersection(int row, int col) {
        Intersection intersection = new Intersection(row, col);
        grid[row][col] = intersection;
        return intersection;
    }
}
