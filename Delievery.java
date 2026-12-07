
import java.util.Scanner;
class Delivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter delivery distance: ");
        double distance = sc.nextDouble();
        System.out.print("Are you a member? (yes/no): ");
        String member = sc.next();

        double charge = 0;

        if (amount < 0 || distance < 0) {
            System.out.println("Invalid input");
            return;
        }
        if (amount < 1000) {
            charge = 50;
            if (distance > 5) {
                charge = charge + (distance - 5) * 10;
            }
        }
        if (member.equalsIgnoreCase("yes")) {
            charge = charge / 2;
        }

        System.out.println("Delivery Charge: " + charge);
        System.out.println("Total Amount: " + (amount + charge));
    }
}
