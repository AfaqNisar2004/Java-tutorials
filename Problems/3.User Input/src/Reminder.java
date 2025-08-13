import java.util.Scanner;
public class Reminder{
    public static void main (String [] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the First number:");
        int number= scanner.nextInt();
        System.out.print("Enter the Second number:");
        int divisor= scanner.nextInt();
        int remainder =number%divisor;
        System.out.print("Quotient = "+remainder);
        scanner.close();

    }
}
