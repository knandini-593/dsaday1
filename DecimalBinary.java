
import java.util.Scanner;
class DecimalBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter positive number");
            return;
        }

        int binary = 0, place = 1;

        if (n == 0) {
            System.out.println("Binary: 0");
            return;
        }

        while (n > 0) {
            int rem = n % 2;
            binary = binary + rem * place;
            place = place * 10;
            n = n / 2;
        }

        System.out.println("Binary: " + binary);
    }
}
