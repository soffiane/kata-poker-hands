package codingame;


import codingame.model.Card;
import codingame.model.PokerHand;
import codingame.model.enums.Combination;
import codingame.model.enums.Rank;
import codingame.model.enums.Suit;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PokerHandTest {

    private List<Card> createHand(String... cards) {
        return Stream.of(cards)
                .map(card -> new Card(Rank.fromString(card.substring(0, card.length() - 1)),
                        Suit.fromString(card.substring(card.length() - 1))))
                .toList();
    }

    @Test
    void testHighCard() {
        PokerHand hand = new PokerHand(createHand("2H", "4D", "6S", "8C", "TH"));
        assertEquals(Combination.HIGH_CARD, hand.getCombination());
        assertTrue(hand.toString().contains("high card : TEN"));
    }

    @Test
    void testPair() {
        PokerHand hand = new PokerHand(createHand("2H", "2D", "6S", "8C", "TH"));
        assertEquals(Combination.PAIR, hand.getCombination());
    }

    @Test
    void testTwoPairs() {
        PokerHand hand = new PokerHand(createHand("2H", "2D", "6S", "6C", "TH"));
        assertEquals(Combination.TWO_PAIRS, hand.getCombination());
    }

    @Test
    void testThreeOfAKind() {
        PokerHand hand = new PokerHand(createHand("2H", "2D", "2S", "8C", "TH"));
        assertEquals(Combination.THREE_OF_A_KIND, hand.getCombination());
        assertTrue(hand.toString().contains("of 2"));
    }

    @Test
    void testStraight() {
        PokerHand hand = new PokerHand(createHand("5H", "6D", "7S", "8C", "9H"));
        assertEquals(Combination.STRAIGHT, hand.getCombination());
    }

    @Test
    void testFlush() {
        PokerHand hand = new PokerHand(createHand("2H", "4H", "6H", "8H", "TH"));
        assertEquals(Combination.FLUSH, hand.getCombination());
        assertTrue(hand.toString().contains("of HEARTS"));
    }

    @Test
    void testFullHouse() {
        PokerHand hand = new PokerHand(createHand("2H", "2D", "2S", "8C", "8H"));
        assertEquals(Combination.FULL_HOUSE, hand.getCombination());
        assertTrue(hand.toString().contains("2 over 8"));
    }

    @Test
    void testFourOfAKind() {
        PokerHand hand = new PokerHand(createHand("2H", "2D", "2S", "2C", "TH"));
        assertEquals(Combination.FOUR_OF_A_KIND, hand.getCombination());
        assertTrue(hand.toString().contains("of 2"));
    }

    @Test
    void testStraightFlush() {
        PokerHand hand = new PokerHand(createHand("5H", "6H", "7H", "8H", "9H"));
        assertEquals(Combination.STRAIGHT_FLUSH, hand.getCombination());
    }

    @Test
    void testRoyalFlush() {
        PokerHand hand = new PokerHand(createHand("TH", "JH", "QH", "KH", "AH"));
        assertEquals(Combination.STRAIGHT_FLUSH, hand.getCombination());
    }

    @Test
    void testHandComparison() {
        PokerHand pair = new PokerHand(createHand("2H", "2D", "3S", "4C", "5H"));
        PokerHand twoPairs = new PokerHand(createHand("2H", "2D", "3S", "3C", "5H"));
        PokerHand threeOfAKind = new PokerHand(createHand("2H", "2D", "2S", "4C", "5H"));

        assertTrue(pair.compareTo(twoPairs) < 0);
        assertTrue(twoPairs.compareTo(threeOfAKind) < 0);
        assertTrue(threeOfAKind.compareTo(pair) > 0);
    }

    @Test
    void testTieBreaker() {
        PokerHand hand1 = new PokerHand(createHand("2H", "2D", "3S", "4C", "5H"));
        PokerHand hand2 = new PokerHand(createHand("2H", "2D", "3S", "4C", "6H"));

        assertTrue(hand1.compareTo(hand2) < 0);
        assertTrue(hand2.compareTo(hand1) > 0);

        PokerHand hand3 = new PokerHand(createHand("2H", "2D", "3S", "4C", "5H"));
        assertEquals(0, hand1.compareTo(hand3));
    }
}