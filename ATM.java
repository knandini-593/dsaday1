
import java.util.Scanner;
class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount % 100 != 0) {
            System.out.println("Enter amount in multiples of 100");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else if (balance - amount < 1000) {
            System.out.println("Minimum balance of 1000 required");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }
    }
}
