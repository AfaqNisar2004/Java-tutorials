import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1 = 0;

        int num2 = 1;

        int n;
        System.out.print("Enter the number of series you want to print!: ");
        n = scanner.nextInt();

        int num3;
        for (int i = 1; i <= n; i++) {
            System.out.println(num1);
            num3 = num1 + num2;
            num1 = num2;
            num2 = num3;

        }
        System.out.println();
        scanner.close();
    }
}
