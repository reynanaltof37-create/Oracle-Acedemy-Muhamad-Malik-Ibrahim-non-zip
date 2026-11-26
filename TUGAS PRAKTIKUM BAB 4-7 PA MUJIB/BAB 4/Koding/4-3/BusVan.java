import java.util.Scanner;

public class BusVan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang: ");
        int orang = input.nextInt();

        if (orang < 0) {
            System.out.println("Jumlah orang tidak boleh negatif.");
        } else {
            int bus = orang / 45;
            int van = orang % 45;

            System.out.println("Jumlah bus yang diperlukan: " + bus);
            System.out.println("Jumlah orang yang naik van: " + van);
        }

        input.close();
    }
}
