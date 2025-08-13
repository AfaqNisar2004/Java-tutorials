import java.util.Scanner;
public class username {
    public static void main(String[]args){

        Scanner scanner = new Scanner(System.in);

        // username confirmation
        //   username characters must be 4-8 characters

        String username="";
        System.out.print("Enter username: ");
        username=scanner.nextLine();

        if(username.length() < 4 || username.length() > 12){
            System.out.println("Username must be 4-12 characters");

        } else if (username.contains("  ") || username.contains("_")) {
            System.out.println("Username cannot contain spaces or underscores");
            
        }
         else
        System.out.println("welcome "+username);

    }
}
