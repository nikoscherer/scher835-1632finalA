import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("File to read from (data/): ");
        String fileName = "data/" + scanner.nextLine().trim();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                // End of input
                if (line.equals("0")) break;

                // Create a new graph for each maze
                String name = line.trim();
                Maze maze = new Maze();

                System.out.println(name);

                // Read start and end information
                String[] arguments = br.readLine().trim().split("\\s+");

                maze.start = maze.getOrCreateIntersection(
                        Integer.parseInt(arguments[0]),
                        Integer.parseInt(arguments[1])
                );

                maze.startDirection = Direction.valueOf(arguments[2]);

                maze.end = maze.getOrCreateIntersection(
                        Integer.parseInt(arguments[3]),
                        Integer.parseInt(arguments[4])
                );

                // Read intersections until 0
                while ((line = br.readLine()) != null) {

                    arguments = line.trim().split("\\s+");

                    if (arguments[0].equals("0")) break;

                    int row = Integer.parseInt(arguments[0]);
                    int col = Integer.parseInt(arguments[1]);

                    Intersection n = maze.getOrCreateIntersection(row, col);

                    // Read directional signs
                    for (int i = 2; i < arguments.length - 1; i++) {

                        String sign = arguments[i];

                        Direction direction = Direction.valueOf(
                                sign.substring(0, 1)
                        );

                        ArrayList<Turn> turns = new ArrayList<>();

                        for (int j = 1; j < sign.length(); j++) {
                            turns.add(Turn.valueOf(
                                    sign.substring(j, j + 1)
                            ));
                        }

                        n.rules.put(direction, turns);
                    }
                }

                // Maze ready
                maze.run();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
