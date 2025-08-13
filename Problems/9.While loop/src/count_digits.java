import java.util.Scanner;

public class count_digits {
    public static void main(String[]args){


        Scanner scanner = new Scanner(System.in);
        int num;
        int count =0;
        System.out.println("Enter the number of digits");
        num=scanner.nextInt();

        while(num!=0) {
            num /= 10;
            count++;
        }

        System.out.println(count);
            scanner.close();


    }
}
