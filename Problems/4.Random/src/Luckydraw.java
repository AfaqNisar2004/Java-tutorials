import java.util.Scanner;
import java.util.Random;
public class Luckydraw {
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        Random  random=new Random();

        System.out.print("Enter your name: ");
        String name=scanner.nextLine();

        int num;
        num=random.nextInt(1000,9999);
        System.out.println("The lucky number for "+name+ " is "+num);
        scanner.close();
    }

}