import java.util.Scanner;
public class Sum_two_numbers {
    public static void main (String [] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the First number:");
        int Fist= scanner.nextInt();
        System.out.print("Enter the Second number:");
        int Second= scanner.nextInt();
        int sum =Fist+Second;
        System.out.print("Sum = "+sum);



    }
}
