import java.util.Scanner;

public class Even_odd {
    public static void main(String[]args){

        Scanner scanner=new Scanner(System.in);
        int num;
        System.out.println("Enter a number: ");
        num=scanner.nextInt();

        System.out.println(checkEvenOdd(num));
    }

    static String checkEvenOdd(int num) {
        if (num%2==0) {

            return "It is even";
        }
    else {
            return "It is odd";
        }
    }
}

