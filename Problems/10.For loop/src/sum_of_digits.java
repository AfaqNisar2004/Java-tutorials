import java.util.Scanner;

public class sum_of_digits {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num;
        int sum = 0;

        System.out.println("Enter the number:");
        num = scanner.nextInt();

        for (; num != 0; num /= 10) {
            int digit = num % 10;
            sum += digit;
        }

        System.out.println("Sum of digits is: " + sum);
    }
}
