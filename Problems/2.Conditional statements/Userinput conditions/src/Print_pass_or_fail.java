import java.util.Scanner;
public class Print_pass_or_fail
{
    public static void main(String []args){
        Scanner scanner=new Scanner(System.in);
        int marks;
        System.out.println("Enter the marks out of 100: ");
        marks=scanner.nextInt();

        if(marks>=40){
            System.out.println("pass");
        }
        else {
            System.out.println("Fail");
        }

        scanner.close();
    }
}
