import java.util.Scanner;
public class EmployeeAttendence {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double salary,perDaySalary,payableSalary;
        int workingDays,presentDays;
        System.out.println("Enter monthly salary:");
        salary=sc.nextDouble();
        System.out.println("Enter total working days:");
        workingDays=sc.nextInt();
        System.out.println("Enter actual present days:");
        presentDays=sc.nextInt();
        if(workingDays>0&&presentDays>=0&&presentDays<=workingDays){
            perDaySalary=salary/workingDays;
            payableSalary = perDaySalary * presentDays;

            System.out.println("Monthly Salary: " + salary);
            System.out.println("Working Days: " + workingDays);
            System.out.println("Present Days: " + presentDays);
            System.out.println("Absent Days: " + (workingDays - presentDays));
            System.out.println("Payable Salary: " + payableSalary);
        } else {
            System.out.println("Invalid Attendance Details");
        }

        sc.close();
    }
}
