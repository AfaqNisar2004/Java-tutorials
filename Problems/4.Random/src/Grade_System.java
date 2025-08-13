import java.util.Scanner;
public class Grade_System {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter marks (0 to 100): ");
        int marks = scanner.nextInt();
        if (marks >= 90) {
            System.out.println("Excellent");
        } else if (marks >= 80) {
            System.out.println("Very Good");
        } else if (marks >= 70) {
            System.out.println("Good");

        } else if (marks >= 60) {
            System.out.println("Average");

        } else {
            System.out.println("Need improvements");

        }
        scanner.close();
    }
}
