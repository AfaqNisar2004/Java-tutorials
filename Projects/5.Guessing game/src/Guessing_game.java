import java.util.Random;
import java.util.Scanner;

public class Guessing_game {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        Random random = new Random();

        int guess;
        int attempts=0;
        int random_Number = random.nextInt(1,11);

        do{
            System.out.print("Enter a guess: ");
            guess=scanner.nextInt();
            attempts++;
         if(guess<random_Number){

             System.out.println("Guess is too low");
         }else if(guess > random_Number){
             System.out.println("Guess is too high ");
         }else
             System.out.println("The number is "+random_Number);
             System.out.println("The number of attempts is "+attempts);

        }while(guess!=random_Number);
        System.out.println("You have won");

    }
}
