
import java.util.Scanner;
class Insurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter vehicle type (car/bike/truck): ");
        String type = sc.next().toLowerCase();
        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();
        System.out.print("Enter engine capacity: ");
        int cc = sc.nextInt();

        double premium = 0;

        switch (type) {
            case "car": premium = 5000; break;
            case "bike": premium = 2000; break;
            case "truck": premium = 10000; break;
            default:
                System.out.println("Invalid vehicle type");
                return;
        }

        if (age < 0 || cc <= 0) {
            System.out.println("Invalid details");
            return;
        }
        if (age > 10) {
            premium = premium + premium * 0.20;
        }
        if ((type.equals("car") || type.equals("truck")) && cc > 1500) {
            premium = premium + 2000;
        }

        System.out.println("Insurance Premium: " + premium);
    }
}
