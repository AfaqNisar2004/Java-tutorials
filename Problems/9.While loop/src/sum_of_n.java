import java.util.Scanner;

public class sum_of_n {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter a number: ");
        n=scanner.nextInt();
        int i=1;
        int sum=0;
        while (i <= n) {
            sum+=i;
            i++;
        }
        System.out.println(sum);
        scanner.close();
    }
    }

