import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        int num;
        System.out.print("Enter a number: ");
        num=scanner.nextInt();
        int result=1;

        if(num<=0) {
            System.out.print("Factorial can't be negative or zero");
        }else
         for(int i=1;i<num+1;i++) {
             result *= i;
             System.out.println(result);
         }
    }
}
