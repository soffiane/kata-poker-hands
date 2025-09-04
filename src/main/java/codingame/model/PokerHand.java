package codingame.model;

import codingame.model.enums.Combination;
import codingame.model.enums.Rank;
import codingame.model.enums.Suit;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * A poker hand consists of 5 cards dealt from the deck. Poker hands are ranked by the following partial order from lowest to highest.
 * <p>
 * High Card: Hands which do not fit any higher category are ranked by the value of their highest card. If the highest cards have the same value, the hands are ranked by the next highest, and so on.
 * Pair: 2 of the 5 cards in the hand have the same value. Hands which both contain a pair are ranked by the value of the cards forming the pair. If these values are the same, the hands are ranked by the values of the cards not forming the pair, in decreasing order.
 * Two Pairs: The hand contains 2 different pairs. Hands which both contain 2 pairs are ranked by the value of their highest pair. Hands with the same highest pair are ranked by the value of their other pair. If these values are the same the hands are ranked by the value of the remaining card.
 * Three of a Kind: Three of the cards in the hand have the same value. Hands which both contain three of a kind are ranked by the value of the 3 cards.
 * Straight: Hand contains 5 cards with consecutive values. Hands which both contain a straight are ranked by their highest card.
 * Flush: Hand contains 5 cards of the same suit. Hands which are both flushes are ranked using the rules for High Card.
 * Full House: 3 cards of the same value, with the remaining 2 cards forming a pair. Ranked by the value of the 3 cards.
 * Four of a kind: 4 cards with the same value. Ranked by the value of the 4 cards.
 * Straight flush: 5 cards of the same suit with consecutive values. Ranked by the highest card in the hand.
 */
public class PokerHand implements Comparable<PokerHand> {

    private List<Card> hand;
    private Combination combination;
    private Map<Rank, Integer> identicRanks = new HashMap<>();

    public PokerHand(List<Card> hand) {
        this.hand = hand.stream().sorted(Comparator.comparing(Card::rank)).collect(Collectors.toList());
        this.combination = calculateRank(this.hand);
    }

    public Combination getCombination() {
        return combination;
    }

    private Combination calculateRank(List<Card> hand) {
        calculateIdenticalRanks(hand);
        if (isStraightFlush()) {
            combination = Combination.STRAIGHT_FLUSH;
        } else if (isFourOfAKind()) {
            combination = Combination.FOUR_OF_A_KIND;
        } else if (isFullHouse()) {
            combination = Combination.FULL_HOUSE;
        } else if (isFlush()) {
            combination = Combination.FLUSH;
        } else if (isStraight()) {
            combination = Combination.STRAIGHT;
        } else if (isThreeOfAKind()) {
            combination = Combination.THREE_OF_A_KIND;
        } else if (isTwoPair()) {
            combination = Combination.TWO_PAIRS;
        } else if (isPair()) {
            combination = Combination.PAIR;
        } else {
            combination = Combination.HIGH_CARD;
        }
        return combination;
    }

    private void calculateIdenticalRanks(List<Card> hand) {
        Rank lastIndex = hand.get(0).rank();
        int nb = 1;
        for (int i = 1; i < hand.size(); i++) {
            Rank nextIndex = hand.get(i).rank();
            if (nextIndex == lastIndex) {
                nb++;
            } else {
                if (nb > 1) {
                    identicRanks.put(lastIndex, nb);
                }
                nb = 1;
            }
            lastIndex = nextIndex;
        }
        if (nb > 1) {
            identicRanks.put(lastIndex, nb);
        }
    }

    private boolean isStraightFlush() {
        return isFlush() && isStraight();
    }

    private boolean isTwoPair() {
        return isSomeOfAKind(2, 2);
    }

    private boolean isFullHouse() {
        return isSomeOfAKind(2, 3);
    }

    private boolean isFourOfAKind() {
        return isSomeOfAKind(1, 4);
    }

    private boolean isThreeOfAKind() {
        return isSomeOfAKind(1, 3);
    }

    private boolean isPair() {
        return isSomeOfAKind(1, 2);
    }

    private boolean isSomeOfAKind(int size, int n) {
        return identicRanks.size() == size
                && identicRanks.entrySet().stream().anyMatch(e -> e.getValue() == n);
    }

    private boolean isFlush() {
        Suit suit = hand.get(0).suit();
        for (int i = 1; i < hand.size(); i++) {
            if (suit != hand.get(i).suit()) {
                return false;
            }
        }
        return true;
    }

    private boolean isStraight() {
        int lastIndex = hand.get(0).rank().getValue();
        for (int i = 1; i < hand.size(); i++) {
            int nextIndex = hand.get(i).rank().getValue();
            if (nextIndex != lastIndex + 1) {
                return i == 4 && lastIndex == Rank.FIVE.getValue() && nextIndex == Rank.ACE.getValue();
            }
            lastIndex = nextIndex;
        }
        return true;
    }

    @Override
    public int compareTo(PokerHand o) {
        if ((this.combination.ordinal() - o.combination.ordinal()) != 0) {
            return this.combination.ordinal() - o.combination.ordinal();
        } else {
            Card card = this.hand.get(4);
            Card cardO = o.hand.get(4);
            return card.rank().ordinal() - cardO.rank().ordinal();
        }
    }

    @Override
    public String toString() {
        return switch (this.combination) {
            case HIGH_CARD -> combination.getLabel() + " : " + hand.get(4).rank();
            case THREE_OF_A_KIND, FOUR_OF_A_KIND -> combination.getLabel() + " of " + getRankWithHighestCount();
            case PAIR, TWO_PAIRS, STRAIGHT -> combination.getLabel();
            case FLUSH, STRAIGHT_FLUSH -> combination.getLabel() + " of " + hand.get(0).suit().toString();
            case FULL_HOUSE ->
                    combination.getLabel() + " : " + getRankWithHighestCount() + " over " + getRankWithLowestCount();
        };
    }

    private int getRankWithHighestCount() {
        Rank rank = identicRanks.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseThrow();
        return rank.getValue();
    }

    private int getRankWithLowestCount() {
        Rank rank = identicRanks.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseThrow();
        return rank.getValue();
    }

}
