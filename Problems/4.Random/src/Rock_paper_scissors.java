import java.util.Random;
import java.util.Scanner;
public class Rock_paper_scissors {
    public static void main(String[]args){
        Scanner scanner =new Scanner(System.in);
        Random random = new Random();
        String choice[]={"rock","paper","scissors"};
        String computer;
        String player="";
        System.out.print("Enter your move (rock,paper,scissors)! ");
        player=scanner.nextLine();

        computer=choice[random.nextInt(3)];
        System.out.println("Computer's move:"+computer);
        scanner.close();
        if(player.equals("paper") && computer.equals("rock")){
            System.out.println("You win");
        }
        else if(player.equals("scissors") && computer.equals("paper")){
            System.out.println("You win");
        }
        else if (player.equals("rock") && computer.equals("scissors")) {
            System.out.println("You win");

        }
        else if (player.equals("paper") && computer.equals("paper")) {
            System.out.println("Tie");

        }
        else if (player.equals("rock") && computer.equals("rock")) {
            System.out.println("Tie");


        }
        else if (player.equals("scissors") && computer.equals("scissors")) {
            System.out.println("Tie");

        }
        else {
            System.out.println("you lose/Try again!");
        }
        scanner.close();
    }

}
