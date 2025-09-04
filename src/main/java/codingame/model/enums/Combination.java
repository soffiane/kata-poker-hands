package codingame.model.enums;

public enum Combination {
    HIGH_CARD,
    PAIR,
    TWO_PAIRS,
    THREE_OF_A_KIND,
    STRAIGHT,
    FLUSH,
    FULL_HOUSE,
    FOUR_OF_A_KIND,
    STRAIGHT_FLUSH;

    public String getLabel() {
        return toString().toLowerCase().replaceAll("_", " ");
    }

}
