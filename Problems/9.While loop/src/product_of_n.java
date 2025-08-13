import java.util.Scanner;

public class product_of_n {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int mult=1;
        int n;
        System.out.print("Enter number of digits: ");
        n=scanner.nextInt();
        while (n!=0) {
            mult*=n%10;
            n/=10;

        }
        System.out.println(mult);
        scanner.close();
    }
}

