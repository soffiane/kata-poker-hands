package codingame.model.enums;

public enum Rank {

    TWO("2", 2),
    THREE("3", 3),
    FOUR("4", 4),
    FIVE("5", 5),
    SIX("6", 6),
    SEVEN("7", 7),
    EIGHT("8", 8),
    NINE("9", 9),
    TEN("T", 10),
    JACK("J", 11),
    QUEEN("Q", 12),
    KING("K", 13),
    ACE("A", 14);

    private final String name;
    private final int value;

    Rank(String name, int index) {
        this.name = name;
        this.value = index;
    }

    public int getValue() {
        return value;
    }

    public static Rank fromString(String text) {
        for (Rank rank : Rank.values()) {
            if (rank.name.equalsIgnoreCase(text)) {
                return rank;
            }
        }
        return null;
    }

}
