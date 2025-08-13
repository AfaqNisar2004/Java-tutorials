import java.util.Scanner;
public class  multiplication_table{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n=0;
        int i=1;
        System.out.println("Enter a number: ");
        n=scanner.nextInt();
        while (i<=12) {
            System.out.println("The product of "+(n*i));
            i++;
        }
        scanner.close();
    }
}

