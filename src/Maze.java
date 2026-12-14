import java.util.*;

public class Maze {
    public Intersection start;
    public Intersection end;

    public Direction startDirection;

    private final Intersection[][] grid = new Intersection[10][10];

    public Maze() {}

    private List<Intersection> reconstructPath(Map<State, State> parent, State goalState) {
        List<Intersection> path = new ArrayList<>();
        for (State cur = goalState; cur != null; cur = parent.get(cur)) {
            path.add(cur.inter);
        }
        path.add(start);
        Collections.reverse(path);
        return path;
    }

    // Use BFS
    public List<Intersection> run() {
        Queue<State> queue = new LinkedList<>();
        HashSet<State> visited = new HashSet<>();
        HashMap<State, State> parent = new HashMap<>();

        int firstRow = start.getRow() + startDirection.getNextRow();
        int firstCol = start.getCol() + startDirection.getNextColumn();
        Intersection firstInter = grid[firstRow][firstCol];
        if (firstInter == null) {
            return Collections.emptyList();
        }

        State initialState = new State(firstInter, startDirection);
        visited.add(initialState);
        queue.add(initialState);
        parent.put(initialState, null);

        while (!queue.isEmpty()) {
            State curr = queue.poll();

            if (curr.inter.equals(end)) {
                return reconstructPath(parent, curr);
            }

            for (Direction nextDir : curr.inter.getNextDirections(curr.dir)) {
                int nextRow = curr.inter.getRow() + nextDir.getNextRow();
                int nextCol = curr.inter.getCol() + nextDir.getNextColumn();
                Intersection nextInter = grid[nextRow][nextCol];
                if (nextInter == null) {
                    continue;
                }

                State nextState = new State(nextInter, nextDir);
                if (!visited.contains(nextState)) {
                    visited.add(nextState);
                    parent.put(nextState, curr);
                    queue.add(nextState);
                }
            }
        }

        return Collections.emptyList();
    }

    public Intersection getOrCreateIntersection(int row, int col) {
        if (grid[row][col] == null) {
            grid[row][col] = new Intersection(row, col);
        }
        return grid[row][col];
    }
}
