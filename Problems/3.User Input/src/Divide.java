import java.util.Scanner;
public class Divide{
    public static void main (String [] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the First number:");
        int numerator= scanner.nextInt();
        System.out.print("Enter the Second number:");
        int denominator= scanner.nextInt();
        int quotient =numerator/denominator;
        System.out.print("Quotient = "+quotient);
        scanner.close();


    }
}
