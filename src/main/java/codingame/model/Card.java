package codingame.model;

import codingame.model.enums.Rank;
import codingame.model.enums.Suit;

public record Card(Rank rank, Suit suit) implements Comparable<Card> {

    @Override
    public int compareTo(Card o) {
        return Integer.compare(this.rank.ordinal(), o.rank.ordinal());
    }
}
