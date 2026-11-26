
import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string pertama: ");
        String kata1 = input.nextLine();

        System.out.print("Masukkan string kedua: ");
        String kata2 = input.nextLine();

        kata1 = kata1.toLowerCase().replaceAll("[^a-z]", "");
        kata2 = kata2.toLowerCase().replaceAll("[^a-z]", "");

        char[] a = kata1.toCharArray();
        char[] b = kata2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Kedua string merupakan anagram.");
        } else {
            System.out.println("Kedua string bukan anagram.");
        }

        input.close();
    }
}
