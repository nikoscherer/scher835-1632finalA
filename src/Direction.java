public enum Direction {
    kNorth,
    kEast,
    kSouth,
    kWest;

    public Direction fromString(String dir) {
        return switch (dir.toUpperCase()) {
            case "N" -> kNorth;
            case "E" -> kEast;
            case "S" -> kSouth;
            case "W" -> kWest;
            default -> null;
        };

    }
}
