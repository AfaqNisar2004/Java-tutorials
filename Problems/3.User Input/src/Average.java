import java.util.Scanner;
public class Average {
    public static void main(String[] args) {

        double First;
        double Second;
        double Third;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number 1:");
        First = scanner.nextInt();
        System.out.print("Enter number 2:");
        Second = scanner.nextInt();
        System.out.print("Enter number 3:");
        Third = scanner.nextInt();
        double average=(First+Second+Third)/3;
        System.out.print("Average: "+average);
        scanner.close();


    }
}
