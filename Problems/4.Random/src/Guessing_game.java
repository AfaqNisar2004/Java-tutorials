import java.util.Scanner;
import java.util.Random;
public class Guessing_game {
    public static void main(String []args){
        Scanner scanner =new Scanner(System.in);
        Random random = new Random();
        int num;
        System.out.print("Guess the number: ");
        num= random.nextInt(1,11);
        num=scanner.nextInt();


        if (num<11){
            System.out.println("You win!");
        }
        else{
            System.out.println("Try again");
        }
        scanner.close();

    }

}
