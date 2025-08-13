import java.util.Scanner;

public class reverse_digits {
    public static  void main(String[]args){

        Scanner scanner=new Scanner(System.in);

        int num;
        System.out.print("Enter the number: ");
        num=scanner.nextInt();
        int reverse=0;

        for (;num!=0;){

            reverse =reverse*10+num%10;
            num/=10;
        }
        System.out.println(reverse);
        scanner.close();
    }
}
