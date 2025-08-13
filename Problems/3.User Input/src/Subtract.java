import java.util.Scanner;
public class Subtract {
    public static void main (String [] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the First number:");
        int Fist= scanner.nextInt();
        System.out.print("Enter the Second number:");
        int Second= scanner.nextInt();
        int difference =Fist-Second;
        System.out.print("Difference = "+difference);



    }
}
