import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DirectionTest {

    @Test
    public void testFromString() {
        assertEquals(Direction.kNorth, Direction.fromString("n"));
        assertEquals(Direction.kEast, Direction.fromString("E"));
        assertNull(Direction.fromString("?"));
    }

    @Test
    public void testDirections() {
        assertEquals(-1, Direction.kNorth.getNextRow());
        assertEquals(0, Direction.kNorth.getNextColumn());
        assertEquals(1, Direction.kSouth.getNextRow());
    }

    @Test
    public void testFromValue() {
        assertEquals(Direction.kNorth, Direction.fromValue(0));
        assertEquals(Direction.kWest, Direction.fromValue(-1));
    }

    @Test
    public void testFromTurn() {
        assertEquals(Direction.kWest, Direction.fromTurn(Direction.kNorth, Turn.kLeft));
        assertEquals(Direction.kEast, Direction.fromTurn(Direction.kNorth, Turn.kRight));
    }
}