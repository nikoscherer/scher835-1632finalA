import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class IntersectionTest {

    @Test
    public void testGetters() {
        Intersection inter = new Intersection(2, 3);
        assertEquals(2, inter.getRow());
        assertEquals(3, inter.getCol());
    }

    @Test
    public void testAddAndGetNextDirections() {
        Intersection inter = new Intersection(1, 2);
        inter.addNextDirection(Direction.kNorth, Direction.kEast);
        inter.addNextDirection(Direction.kNorth, Direction.kWest);

        List<Direction> dirs = inter.getNextDirections(Direction.kNorth);
        assertEquals(2, dirs.size());
        assertTrue(dirs.contains(Direction.kEast));
        assertTrue(dirs.contains(Direction.kWest));
        assertNull(inter.getNextDirections(Direction.kSouth));
    }
}