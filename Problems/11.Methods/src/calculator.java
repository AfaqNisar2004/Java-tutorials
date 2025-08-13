import java.util.Scanner;

public class calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1;
        System.out.println("Enter  number 1: ");
        num1 = scanner.nextInt();

        scanner.nextLine();

        char op;
        System.out.println("Enter the operator(+,-,*,/)");
        op = scanner.nextLine().charAt(0);

        int num2;
        System.out.println("Enter  number 2: ");
        num2 = scanner.nextInt();

        System.out.println(calc(num1, num2, op));

    }

    static String calc(int num1, int num2, char op) {
        switch (op) {
            case '+' -> {
                return (num1 + " + " + num2 + " is: " + (num1 + num2));
            }
            case '-' -> {
                return (num1 + " - " + num2 + " is: " + (num1 - num2));
            }
            case '*' -> {
                return (num1 + " * " + num2 + " is: " + (num1 * num2));
            }
            case '/' -> {
                return (num1 + " * " + num2 + " is: " + (num1 * num2));}

            default -> {
                return "Invalid case";
            }
        }
    }
}