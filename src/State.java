import java.util.Objects;

public class State {
    public final Intersection inter;
    public final Direction dir;

    public State(Intersection inter, Direction dir) {
        this.inter = inter;
        this.dir = dir;
    }
}