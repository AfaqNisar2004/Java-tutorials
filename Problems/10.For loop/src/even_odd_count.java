import java.util.Scanner;
public class even_odd_count {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num;
        System.out.println("Enter the number");
        num = scanner.nextInt();
        int evencount = 0;
        int oddcount = 0;

        for (;num!=0;) {

            int digits=num % 10;

            if (digits % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }

            num /= 10;
        }

        System.out.println("The even digits are: " + evencount);
        System.out.println("The odd digits are: " + oddcount);
        scanner.close();
    }
}
