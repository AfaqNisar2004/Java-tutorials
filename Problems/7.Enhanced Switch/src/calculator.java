import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

                           //calculator using Enhanced switch

        Scanner scanner = new Scanner(System.in);
        double num1;
        System.out.print("Enter the fist number: ");
        num1 = scanner.nextDouble();
        scanner.nextLine();

        char op;
        System.out.print("Enter the operator (+, -, *, /): ");
        op = scanner.nextLine().charAt(0);

        double num2;
        System.out.print("Enter the second number: ");
        num2 = scanner.nextDouble();
        scanner.nextLine();

        switch (op) {
            case '+' -> System.out.println(num1 + " + " + num2 + " is: " + (num1 + num2));
            case '-' -> System.out.println(num1 + " - " + num2 + " is: " + (num1 - num2));
            case '*' -> System.out.println(num1 + " * " + num2 + " is: " + (num1 * num2));
            case '/' -> {
                if (num2 == 0)
                    System.out.println("cannot divide by zero");
                else
                    System.out.println(num1 / num2);
                scanner.close();
            }
            default -> System.out.println("Invalid operator");
        }
    }
}