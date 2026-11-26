package BlackJack;

import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    int nextCard = 0;

    Deck() {
        int cardCount = 0;

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 13; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void shuffle() {
        Random random = new Random();

        for (int i = 0; i < cardArray.length; i++) {
            int index = random.nextInt(52);

            Card temp = cardArray[i];
            cardArray[i] = cardArray[index];
            cardArray[index] = temp;
        }

        nextCard = 0;
    }

    public Card dealCard() {
        if (nextCard >= 52) return null;
        return cardArray[nextCard++];
    }

    public void print() {
        for (Card card : cardArray) {
            System.out.println(card);
        }
    }
}
