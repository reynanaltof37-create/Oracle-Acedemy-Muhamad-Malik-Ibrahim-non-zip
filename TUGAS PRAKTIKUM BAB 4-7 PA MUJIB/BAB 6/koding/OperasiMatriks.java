
import java.util.Scanner;

public class OperasiMatriks {

    static Scanner input = new Scanner(System.in);
    static int[][] A = new int[3][3];
    static int[][] B = new int[3][3];
    static int ordo = 2;

    // Method memasukkan matriks
    public static void inputMatriks(int[][] matriks, String nama) {
        System.out.println("Masukkan elemen Matriks " + nama + ":");

        for (int i = 0; i < ordo; i++) {
            for (int j = 0; j < ordo; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matriks[i][j] = input.nextInt();
            }
        }
    }

    // Method menampilkan matriks
    public static void tampilMatriks(int[][] matriks) {
        for (int i = 0; i < ordo; i++) {
            for (int j = 0; j < ordo; j++) {
                System.out.print(matriks[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Method penjumlahan
    public static void tambah() {
        int[][] hasil = new int[3][3];

        for (int i = 0; i < ordo; i++) {
            for (int j = 0; j < ordo; j++) {
                hasil[i][j] = A[i][j] + B[i][j];
            }
        }

        tampilMatriks(hasil);
    }

    // Method pengurangan
    public static void kurang() {
        int[][] hasil = new int[3][3];

        for (int i = 0; i < ordo; i++) {
            for (int j = 0; j < ordo; j++) {
                hasil[i][j] = A[i][j] - B[i][j];
            }
        }

        tampilMatriks(hasil);
    }

    // Method perkalian
    public static void kali() {
        int[][] hasil = new int[3][3];

        for (int i = 0; i < ordo; i++) {
            for (int j = 0; j < ordo; j++) {
                for (int k = 0; k < ordo; k++) {
                    hasil[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        tampilMatriks(hasil);
    }

    public static void main(String[] args) {

        char pilihan;

        do {
            System.out.println("\n=== MENU OPERASI MATRIKS ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.next().charAt(0);

            switch (pilihan) {
                case 'a':
                    inputMatriks(A, "A");
                    break;

                case 'b':
                    inputMatriks(B, "B");
                    break;

                case 'c':
                    System.out.println("Hasil A + B:");
                    tambah();
                    break;

                case 'd':
                    System.out.println("Hasil A - B:");
                    kurang();
                    break;

                case 'e':
                    System.out.println("Hasil A * B:");
                    kali();
                    break;

                case 'f':
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 'f');

        input.close();
    }
}
