package BlackJack;

public class Card {
    String suit, name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }

    public String getName(int n) {
        String[] names = {
            "Ace", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen", "King"
        };
        return names[n - 1];
    }

    public int getPoints(String name) {
        if (name.equals("Ace")) return 11;
        if (name.equals("Jack") || name.equals("Queen")
                || name.equals("King")) return 10;
        return Integer.parseInt(name);
    }

    public String getSuit(int n) {
        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };
        return suits[n - 1];
    }
}
