import java.util.Random;
import java.util.Scanner;

public class game {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choice = {"Snake", "Water", "Gun"};

        System.out.print("Enter your move:");
        String player=scanner.nextLine();

        String computer = getComputerChoice(choice);
        System.out.println("Computer move:" +computer);

        getUserChoice(player, computer);


        scanner.close();

    }

    static void getUserChoice(String player, String computer) {
        if (player.equalsIgnoreCase(computer)) {
            System.out.println("It's a tie!");
        } else if (player.equalsIgnoreCase("Snake") && computer.equalsIgnoreCase("Water") ||
                player.equalsIgnoreCase("Water") && computer.equalsIgnoreCase("Gun") ||
                player.equalsIgnoreCase("Gun") && computer.equalsIgnoreCase("Snake")) {
            System.out.println("Player wins");
    } else {
            System.out.println("Computer wins");
        }
    }

    static String getComputerChoice(String[] choices) {
        Random random = new Random();
        return choices[random.nextInt(choices.length)];

    }
}


