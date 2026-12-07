
import java.util.Scanner;
class StudentRank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            names[i] = sc.next();
            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            rank[i] = 1;
            for (int j = 0; j < n; j++) {
                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        System.out.println("Student Rank List:");
        for (int r = 1; r <= n && r <= 3; r++) {
            for (int i = 0; i < n; i++) {
                if (rank[i] == r) {
                    System.out.println(rank[i] + " " + names[i] + " " + marks[i]);
                }
            }
        }
    }
}
