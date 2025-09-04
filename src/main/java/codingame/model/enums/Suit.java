package codingame.model.enums;

public enum Suit {

    CLUBS("C"),
    DIAMONDS("D"),
    HEARTS("H"),
    SPADES("S");

    private final String name;

    Suit(String name) {
        this.name = name;
    }

    public static Suit fromString(String text) {
        for (Suit b : Suit.values()) {
            if (b.name.equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}
