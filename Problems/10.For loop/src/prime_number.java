import java.util.Scanner;

public class prime_number {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num;
        boolean is_prime = true;

        System.out.println("Enter a number:");
        num = scanner.nextInt();

        if (num <= 1) {
            is_prime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    is_prime = false;
                    break;
                }
            }
        }

        if (is_prime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }

        scanner.close();
    }
}
