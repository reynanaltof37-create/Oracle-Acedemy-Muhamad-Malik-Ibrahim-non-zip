import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan operator (+, -, *, /, %): ");
        char operator = input.next().charAt(0);

        System.out.print("Masukkan bilangan kedua: ");
        double angka2 = input.nextDouble();

        double hasil = 0;
        boolean valid = true;

        switch (operator) {
            case '+':
                hasil = angka1 + angka2;
                break;
            case '-':
                hasil = angka1 - angka2;
                break;
            case '*':
                hasil = angka1 * angka2;
                break;
            case '/':
                if (angka2 == 0) {
                    System.out.println("Tidak dapat membagi dengan nol.");
                    valid = false;
                } else {
                    hasil = angka1 / angka2;
                }
                break;
            case '%':
                if (angka2 == 0) {
                    System.out.println("Tidak dapat menghitung modulo dengan nol.");
                    valid = false;
                } else {
                    hasil = angka1 % angka2;
                }
                break;
            default:
                System.out.println("Operator tidak dikenal.");
                valid = false;
        }

        if (valid) {
            System.out.println("Hasil: " + hasil);
        }

        input.close();
    }
}
