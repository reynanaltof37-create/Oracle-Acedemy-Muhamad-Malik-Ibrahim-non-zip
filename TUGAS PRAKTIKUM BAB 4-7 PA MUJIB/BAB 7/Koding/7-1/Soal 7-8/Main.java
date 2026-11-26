
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {

        Scanner input = new Scanner(System.in);

        // Menyiapkan tempat untuk 5 kartu
        Card[] hand = new Card[5];

        int totalPoints = 0;
        int jumlahKartu = 0;
        String jawaban;

        // Membuat kartu pertama
        int suitNumber = (int)(Math.random() * 4.0 + 1);
        int faceNumber = (int)(Math.random() * 13.0 + 1);

        hand[jumlahKartu] = new Card(suitNumber, faceNumber);
        jumlahKartu++;

        // Membuat kartu kedua
        suitNumber = (int)(Math.random() * 4.0 + 1);
        faceNumber = (int)(Math.random() * 13.0 + 1);

        hand[jumlahKartu] = new Card(suitNumber, faceNumber);
        jumlahKartu++;

        // Menghitung total poin dua kartu
        for (int i = 0; i < jumlahKartu; i++) {
            totalPoints += hand[i].getPoints();
        }

        // Menampilkan dua kartu pertama
        System.out.println("=== PERMAINAN KARTU ===");

        for (int i = 0; i < jumlahKartu; i++) {
            System.out.println("Kartu " + (i + 1) + " : " + hand[i]);
            System.out.println("Poin         : " + hand[i].getPoints());
        }

        System.out.println("Total Poin   : " + totalPoints);

        // Loop untuk menambahkan kartu
        while (totalPoints <= 21 && jumlahKartu < 5) {

            System.out.print("\nIngin mengambil kartu lagi? (ya/tidak): ");
            jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("ya")) {

                // Membuat kartu baru
                suitNumber = (int)(Math.random() * 4.0 + 1);
                faceNumber = (int)(Math.random() * 13.0 + 1);

                hand[jumlahKartu] = new Card(suitNumber, faceNumber);
                jumlahKartu++;

                // Menghitung ulang total poin
                totalPoints = 0;

                for (int i = 0; i < jumlahKartu; i++) {
                    totalPoints += hand[i].getPoints();
                }

                // Menampilkan semua kartu
                System.out.println("\n=== KARTU DALAM HAND ===");

                for (int i = 0; i < jumlahKartu; i++) {
                    System.out.println("Kartu " + (i + 1) + " : " + hand[i]);
                    System.out.println("Poin         : " + hand[i].getPoints());
                }

                System.out.println("Total Poin   : " + totalPoints);

            } else if (jawaban.equalsIgnoreCase("tidak")) {
                System.out.println("\nKamu memilih berhenti mengambil kartu.");
                break;

            } else {
                System.out.println("Masukkan jawaban ya atau tidak!");
            }

            // Memeriksa total poin
            if (totalPoints > 21) {
                System.out.println("\nGAME OVER! Total poin melebihi 21.");
            }

            if (jumlahKartu == 5) {
                System.out.println("\nJumlah kartu sudah mencapai 5!");
            }
        }

        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Jumlah Kartu : " + jumlahKartu);
        System.out.println("Total Poin   : " + totalPoints);

        if (totalPoints > 21) {
            System.out.println("Hasil        : KALAH!");
        } else {
            System.out.println("Hasil        : SELESAI!");
        }

        input.close();
    }
}
