
import java.util.Scanner;
class StrongRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            int n = i, sum = 0;

            if (n < 0) continue;
            do {
                int digit = n % 10;
                int fact = 1;
                for (int j = 1; j <= digit; j++) {
                    fact = fact * j;
                }
                sum = sum + fact;
                n = n / 10;
            } while (n > 0);

            if (sum == i) {
                System.out.println(i);
            }
        }
    }
}
