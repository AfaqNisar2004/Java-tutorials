import java.util.Scanner;
public class number_checker {

    public  static void main(String []args){

        Scanner scanner=new Scanner(System.in);

        int num =0;
        System.out.println("Enter the number :");
        num=scanner.nextInt();

        if(num > 0){
            System.out.println("It is positive number");
        } else if(num < 0) {
            System.out.println("It is negetive");

        }
        else {
            System.out.println("It is zero");
        }
        scanner.close();
    }
}
