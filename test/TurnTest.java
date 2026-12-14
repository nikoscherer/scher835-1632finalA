import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TurnTest {

    @Test
    public void testFromString() {
        assertEquals(Turn.kLeft, Turn.fromString("l"));
        assertEquals(Turn.kRight, Turn.fromString("R"));
        assertEquals(Turn.kForward, Turn.fromString("F"));
        assertNull(Turn.fromString("?"));
    }

    @Test
    public void testGetTurnValue() {
        assertEquals(-1, Turn.kLeft.getTurnValue());
        assertEquals(0, Turn.kForward.getTurnValue());
        assertEquals(1, Turn.kRight.getTurnValue());
    }
}