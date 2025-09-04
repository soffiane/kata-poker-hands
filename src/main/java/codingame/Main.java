package codingame;

import codingame.model.Card;
import codingame.model.PokerHand;
import codingame.model.utils.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            List<String> lines = Files.readAllLines(Paths.get("src/main/resources/input.txt"));

            for (String line : lines) {
                String[] cards = line.split("\\s+");

                int whiteStartIndex = -1;
                for (int i = 0; i < cards.length; i++) {
                    if (cards[i].equals("White:")) {
                        whiteStartIndex = i + 1;
                        break;
                    }
                }

                if (whiteStartIndex == -1) {
                    System.out.println("Could not find 'White:' in line: " + line);
                    continue;
                }

                // Extract card strings (skip "Black:" and "White:" markers)
                String[] blackCardsInput = new String[5];
                String[] whiteCardsInput = new String[5];

                System.arraycopy(cards, 1, blackCardsInput, 0, 5);
                System.arraycopy(cards, whiteStartIndex, whiteCardsInput, 0, 5);

                List<Card> blackCards = FileUtils.parseCards(blackCardsInput);
                List<Card> whiteCards = FileUtils.parseCards(whiteCardsInput);

                PokerHand blackHand = new PokerHand(blackCards);
                PokerHand whiteHand = new PokerHand(whiteCards);

                System.out.println("\nProcessing: " + line);
                if (blackHand.compareTo(whiteHand) > 0) {
                    System.out.println("Black wins. - with " + blackHand);
                } else if (blackHand.compareTo(whiteHand) < 0) {
                    System.out.println("White wins. - with " + whiteHand);
                } else {
                    System.out.println("Tie");
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }
}
