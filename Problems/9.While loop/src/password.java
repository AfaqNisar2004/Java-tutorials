import java.util.Scanner;

public class password {
    public static void main(String []args){

        Scanner scanner=new Scanner(System.in);
        String password="";
        System.out.println("Enter your password");
        password=scanner.next();

        while (!password.equals("secret123")){
            System.out.println("Enter your password");
            password=scanner.next();
        }
        System.out.println("The password is : "+password);
    }
}
