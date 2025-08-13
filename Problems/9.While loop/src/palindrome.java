import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int rev = 0, num;
        System.out.println("Enter the number of digits");
        num = scanner.nextInt();
        int orig;
        orig = num;

        while (num != 0) {
            int remainder = num % 10;
            rev = rev * 10 + remainder;
            num /= 10;
        }
        if (orig == rev) {
            System.out.println("It is palindrome");
        } else
            System.out.println("It is not a palindrome");
        System.out.println(orig);

        scanner.close();

    }
}

