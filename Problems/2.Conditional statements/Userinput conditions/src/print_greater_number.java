import java.util.Scanner;
public class print_greater_number {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1;
        System.out.print("Enter the first number: ");
        num1 = scanner.nextInt();
        int num2;
        System.out.print("Enter the Second number: ");
        num2 = scanner.nextInt();
        if (num1 > num2) {
            System.out.println("The greatest number is: " + num1);
        } else {
            System.out.println("The greatest number is: " + num2);
        }
        scanner.close();
    }

}
