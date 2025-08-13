import java.util.Scanner;

public class tut8 {
    public static void main(String []args ){

        //While loop is used to repeatedly print a statement unless the condition is true

        Scanner scanner = new Scanner(System.in);
        String name="";


        while (name.isEmpty()){
            System.out.println("Enter your name:");
            name=scanner.nextLine();
        }
        System.out.println("Welcome"+name);

        scanner.close();
    }
}
