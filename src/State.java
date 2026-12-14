import java.util.Objects;

public class State {
    public final Intersection inter;
    public final Direction dir;

    public State(Intersection inter, Direction dir) {
        this.inter = inter;
        this.dir = dir;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof State other)) return false;
        return dir == other.dir &&
                inter.getRow() == other.inter.getRow() &&
                inter.getCol() == other.inter.getCol();
    }
}