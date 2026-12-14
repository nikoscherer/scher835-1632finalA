public enum Turn {
    kLeft(-1),
    kForward(0),
    kRight(1);

    private final int turn_value;

    Turn(int value) {
        this.turn_value = value;
    }

    public int getTurnValue() {
        return turn_value;
    }

    public static Turn fromString(String turn) {
        return switch (turn.toUpperCase()) {
            case "L" -> kLeft;
            case "F" -> kForward;
            case "R" -> kRight;
            default -> null;
        };
    }
}
