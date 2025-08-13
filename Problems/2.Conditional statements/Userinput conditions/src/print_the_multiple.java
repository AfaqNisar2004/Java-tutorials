import java.util.Scanner;
public class print_the_multiple {
    public static void main(String[]args) {

        Scanner scanner = new Scanner(System.in);
        int num;
        System.out.println("Enter the number: ");
        num = scanner.nextInt();
        if (num % 5 == 0) {
            System.out.println("Divisible by 5");
        } else {
            System.out.println("Not divisible by 5");

        }
        scanner.close();
    }
}



