
import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pesan = "";

        for (int i = 1; i <= 10; i++) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            int angka = input.nextInt();

            switch (angka) {
                case 1: pesan += "D"; break;
                case 2: pesan += "W"; break;
                case 3: pesan += "E"; break;
                case 4: pesan += "L"; break;
                case 5: pesan += "H"; break;
                case 6: pesan += "O"; break;
                case 7: pesan += "R"; break;
                default:
                    System.out.println("Angka tidak dikenal, masukkan ulang!");
                    i--;
            }
        }

        System.out.println("Pesan yang telah diuraikan: " + pesan);

        input.close();
    }
}
