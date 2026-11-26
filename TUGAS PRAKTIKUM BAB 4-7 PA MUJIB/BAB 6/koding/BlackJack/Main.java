package BlackJack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Deck deck = new Deck();
        deck.shuffle();

        System.out.println("=== BLACKJACK GAME ===");
        System.out.println("Deck berhasil diacak!");

        // Membuat Hand pemain dan Dealer
        Hand player = new Hand();
        Hand dealer = new Hand();

        // Membagikan 2 kartu kepada pemain
        player.addCard(deck.dealCard());
        player.addCard(deck.dealCard());

        // Membagikan 2 kartu kepada Dealer
        dealer.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());

        System.out.println("\nKartu Anda:");
        player.printHand();

        // Pemain mengambil kartu
        while (player.getPoints() < 21 &&
               player.getCardCount() < 5) {

            System.out.print("\nIngin mengambil kartu lagi? (y/n): ");
            String choice = input.next();

            if (choice.equalsIgnoreCase("y")) {
                player.addCard(deck.dealCard());

                System.out.println("\nKartu Anda:");
                player.printHand();
            } else {
                break;
            }
        }

        // Giliran Dealer
        System.out.println("\n=== GILIRAN DEALER ===");
        System.out.println("Kartu Dealer:");
        dealer.printHand();

        while (dealer.getPoints() < 16 &&
               dealer.getCardCount() < 5) {

            System.out.println("\nDealer mengambil kartu...");
            dealer.addCard(deck.dealCard());
            dealer.printHand();
        }

        // Menentukan hasil permainan
        int playerPoints = player.getPoints();
        int dealerPoints = dealer.getPoints();

        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Poin Anda: " + playerPoints);
        System.out.println("Poin Dealer: " + dealerPoints);

        if (playerPoints > 21) {
            System.out.println("Anda kalah! Poin melebihi 21.");
        } else if (dealerPoints > 21) {
            System.out.println("Anda menang! Dealer melebihi 21.");
        } else if (playerPoints > dealerPoints) {
            System.out.println("Selamat, Anda menang!");
        } else if (playerPoints < dealerPoints) {
            System.out.println("Dealer menang!");
        } else {
            System.out.println("Permainan seri!");
        }

        input.close();
    }
}
