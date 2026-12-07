
import java.util.Scanner;
class NumberWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();

        String[] ones = {"Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"};
        String[] teens = {"Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen", "Seventeen",
            "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        if (n < 100 || n > 999) {
            System.out.println("Enter a three-digit number");
            return;
        }

        int h = n / 100;
        int r = n % 100;
        System.out.print(ones[h] + " Hundred ");

        if (r >= 10 && r <= 19) {
            System.out.println(teens[r - 10]);
        } else {
            System.out.print(tens[r / 10] + " ");
            System.out.println(ones[r % 10]);
        }
    }
}
