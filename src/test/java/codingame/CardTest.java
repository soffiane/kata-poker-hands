package codingame;

import codingame.model.Card;
import codingame.model.enums.Rank;
import codingame.model.enums.Suit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardTest {
    @Test
    void testCardCreation() {
        Card card = new Card(Rank.ACE, Suit.SPADES);
        assertNotNull(card);
        assertEquals(Rank.ACE, card.rank());
        assertEquals(Suit.SPADES, card.suit());
    }

    @Test
    void testCardEquality() {
        Card card1 = new Card(Rank.KING, Suit.HEARTS);
        Card card2 = new Card(Rank.KING, Suit.HEARTS);
        Card card3 = new Card(Rank.QUEEN, Suit.HEARTS);

        assertEquals(card1, card2);
        assertNotEquals(card1, card3);
        assertEquals(card1.hashCode(), card2.hashCode());
    }

    @Test
    void testCardComparison() {
        Card lowerCard = new Card(Rank.TWO, Suit.CLUBS);
        Card higherCard = new Card(Rank.ACE, Suit.CLUBS);

        assertTrue(lowerCard.compareTo(higherCard) < 0);
        assertTrue(higherCard.compareTo(lowerCard) > 0);
        assertEquals(0, lowerCard.compareTo(new Card(Rank.TWO, Suit.DIAMONDS)));
    }

    @Test
    void testCardStringRepresentation() {
        Card card = new Card(Rank.TEN, Suit.DIAMONDS);
        assertTrue(card.toString().contains("TEN"));
        assertTrue(card.toString().contains("DIAMONDS"));
    }
}
