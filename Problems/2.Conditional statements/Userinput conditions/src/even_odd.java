import java.util.Scanner;
public class even_odd {

    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);
        int num;
        System.out.println("Enter the number:");
        num = scanner.nextInt();

        if (num % 2 == 0) {
            System.out.println("It is even");
        } else {
            System.out.println("It is odd");
        }
        scanner.close();
    }
}


