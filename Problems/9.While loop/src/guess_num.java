import java.util.Scanner;

public class guess_num {
    public static void main(String []args){

        Scanner scanner=new Scanner(System.in);

        int num;
        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        while (num!=(7)){
            System.out.print("Enter a number: ");
            num=scanner.nextInt();
        }
        System.out.println("The number is "+num);
        scanner.close();
    }
}
