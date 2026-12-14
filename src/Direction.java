public enum Direction {
    kNorth(0, -1, 0),
    kEast(1, 0, 1),
    kSouth(2, 1, 0),
    kWest(3, 0, -1);

    private final int dir_value;
    private final int nr;
    private final int nc;

    Direction(int value, int nr, int nc) {
        this.dir_value = value;
        this.nr = nr;
        this.nc = nc;
    }

    public int getNextRow() {
        return this.nr;
    }

    public int getNextColumn() {
        return this.nc;
    }

    public static Direction fromString(String dir) {
        return switch (dir.toUpperCase()) {
            case "N" -> kNorth;
            case "E" -> kEast;
            case "S" -> kSouth;
            case "W" -> kWest;
            default -> null;
        };
    }

    public static Direction fromValue(int value) {
        int wrapped = Math.floorMod(value, 4);
        for (Direction d : values()) {
            if (d.dir_value == wrapped) {
                return d;
            }
        }

        return null;
    }

    public static Direction fromTurn(Direction dir_from_origin, Turn turn) {
        int val =
                Math.floorMod(dir_from_origin.dir_value + turn.getTurnValue()
                        , 4);

        return Direction.fromValue(val);
    }
}
