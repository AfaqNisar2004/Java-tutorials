import java.util.Scanner;

public class Tut2 {
    public static void main(String []args ){

         Scanner scanner= new Scanner(System.in);//Scanner class is used for taking input from user

         System.out.print("Enter your name:");

         String new_name=scanner.nextLine();

         System.out.print("Hello "+ new_name);
         scanner.close();
    }
}
