import java.util.Scanner;

public class Ternary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai x: ");
        int x = input.nextInt();

        boolean hasil = (x <= 7) ? true : false;
        System.out.println("Apakah x <= 7? " + hasil);

        input.close();
    }
}
