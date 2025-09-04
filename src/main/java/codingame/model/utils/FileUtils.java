package codingame.model.utils;

import codingame.model.Card;
import codingame.model.enums.Rank;
import codingame.model.enums.Suit;

import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static List<Card> parseCards(String[] cardStrings) {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i <= cardStrings.length - 1; i++) {
            String cardStr = cardStrings[i];
            if (cardStr.length() < 2) {
                throw new IllegalArgumentException("Invalid card format: " + cardStr);
            }

            String rankStr = cardStr.substring(0, cardStr.length() - 1);
            Rank rank = Rank.fromString(rankStr);

            String suitChar = cardStr.substring(cardStr.length() - 1);
            Suit suit = Suit.fromString(suitChar);

            cards.add(new Card(rank, suit));
        }
        return cards;
    }
}
