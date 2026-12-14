import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("File to read from (data/): ");
        String fileName = "data/" + scanner.nextLine().trim();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                if ("END".equals(trimmed)) {
                    break;
                }

                // Start new maze
                String name = trimmed;
                Maze maze = new Maze();
                System.out.println(name);

                // Read header
                // [start row] [start col]
                // [start dir]
                // [end row] [end col]
                String header = br.readLine();
                if (header == null) {
                    break;
                }

                // Split by whitespaces
                String[] arguments = header.trim().split("\\s+");

                // Define start and end intersections
                maze.start = maze.getOrCreateIntersection(
                        Integer.parseInt(arguments[0]),
                        Integer.parseInt(arguments[1])
                );
                maze.startDirection = Direction.fromString(arguments[2]);
                maze.end = maze.getOrCreateIntersection(
                        Integer.parseInt(arguments[3]),
                        Integer.parseInt(arguments[4])
                );

                // Read other rules (intersections and directions)
                while ((line = br.readLine()) != null) {
                    String ruleLine = line.trim();
                    if (ruleLine.isEmpty()) {
                        continue;
                    }

                    arguments = ruleLine.split("\\s+");
                    if (arguments[0].equals("0")) {
                        break;
                    }

                    // Create new intersection
                    int row = Integer.parseInt(arguments[0]);
                    int col = Integer.parseInt(arguments[1]);
                    Intersection n = maze.getOrCreateIntersection(row, col);

                    // Set rules/directions
                    for (int i = 2; i < arguments.length; i++) {
                        if (arguments[i].equals("*")) {
                            break;
                        }

                        Direction dirFromOrigin = Direction.fromString(
                                String.valueOf(arguments[i].charAt(0)));
                        if (dirFromOrigin == null) {
                            continue;
                        }

                        for (int j = 1; j < arguments[i].length(); j++) {
                            Turn nextTurn = Turn.fromString(
                                    String.valueOf(arguments[i].charAt(j)));
                            if (nextTurn != null) {
                                n.addNextDirection(
                                        dirFromOrigin,
                                        Direction.fromTurn(dirFromOrigin, nextTurn));
                            }
                        }
                    }
                }

                // Run maze
                List<Intersection> path = maze.run();
                if (path.isEmpty()) {
                    System.out.println("  No Solution Possible");
                } else {
                    for (int i = 0; i < path.size(); i++) {
                        if (i % 10 == 0) {
                            System.out.print(" ");
                        }
                        Intersection inter = path.get(i);
                        System.out.print(" (" + inter.getRow() + "," + inter.getCol() + ")");
                        if (i % 10 == 9 || i == path.size() - 1) {
                            System.out.println();
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}