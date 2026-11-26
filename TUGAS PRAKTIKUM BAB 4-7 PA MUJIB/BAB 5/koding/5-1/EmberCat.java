import java.util.Scanner;

public class EmberCat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan tinggi ruangan (feet): ");
        double tinggi = input.nextDouble();

        System.out.print("Masukkan panjang ruangan (feet): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (feet): ");
        double lebar = input.nextDouble();

        if (tinggi <= 0 || panjang <= 0 || lebar <= 0) {
            System.out.println("Ukuran ruangan harus lebih dari 0.");
            input.close();
            return;
        }

        // Luas empat dinding ditambah langit-langit (lantai tidak dicat).
        double luas = 2 * tinggi * (panjang + lebar) + panjang * lebar;

        // Cari kombinasi ember 5L dan 1L dengan biaya paling rendah.
        int maksEmber5L = (int) Math.ceil(luas / 1500.0);
        int ember5Terbaik = 0;
        int ember1Terbaik = 0;
        double biayaTerbaik = Double.MAX_VALUE;
        double sisaTerbaik = Double.MAX_VALUE;

        for (int ember5 = 0; ember5 <= maksEmber5L; ember5++) {
            double sisaLuas = luas - (ember5 * 1500.0);
            int ember1 = sisaLuas > 0 ? (int) Math.ceil(sisaLuas / 300.0) : 0;

            double biaya = ember5 * 15.0 + ember1 * 4.0;
            double kapasitas = ember5 * 1500.0 + ember1 * 300.0;
            double sisa = kapasitas - luas;

            if (biaya < biayaTerbaik || (biaya == biayaTerbaik && sisa < sisaTerbaik)) {
                biayaTerbaik = biaya;
                sisaTerbaik = sisa;
                ember5Terbaik = ember5;
                ember1Terbaik = ember1;
            }
        }

        System.out.printf("Luas yang harus dicat: %.2f kaki persegi%n", luas);
        System.out.println("Ember 5 liter: " + ember5Terbaik);
        System.out.println("Ember 1 liter: " + ember1Terbaik);
        System.out.printf("Total biaya: $%.2f%n", biayaTerbaik);

        input.close();
    }
}
