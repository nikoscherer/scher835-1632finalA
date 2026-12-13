public enum Turn {
    kLeft,
    kForward,
    kRight;

    public Turn fromString(String turn) {
        return switch (turn.toUpperCase()) {
            case "L" -> kLeft;
            case "F" -> kForward;
            case "R" -> kRight;
            default -> null;
        };

    }
}
