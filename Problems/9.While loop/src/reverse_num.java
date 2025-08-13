import java.util.Scanner;

public class reverse_num {
    public static void main(String[]args){


        Scanner scanner = new Scanner(System.in);
        int num;
        int rev =0;
        System.out.println("Enter the number of digits");
        num=scanner.nextInt();

        while(num!=0) {
            rev = rev * 10 + num % 10;
            num/= 10;
        }

        System.out.println(rev);
        scanner.close();

    }
}
