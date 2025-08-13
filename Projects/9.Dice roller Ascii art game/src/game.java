import java.util.Random;
import java.util.Scanner;

public class game {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        int numofDice;
        int total = 0;

        System.out.print("Enter the number of dice: ");
        numofDice = scanner.nextInt();

        if (numofDice > 0) {
            for (int i = 0; i < numofDice; i++) {
                int rolled = random.nextInt(1, 7);
                printDIE(rolled);
                System.out.println("You rolled the number " + rolled);
                total += rolled;
            }
            System.out.println("Total: " + total);
        } else
            System.out.println("number dice must not be less of equal to zero!");

        scanner.close();
    }

    static void printDIE(int roll) {

        String dice1= """
                       -------
                      |       |
                      |   ●   |
                      |       |
                       -------
                      """;

        String dice2= """
                       -------
                      | ●     |
                      |       |
                      |     ● |
                       -------
                      """;

        String dice3= """
                       -------
                      | ●     |
                      |   ●   |
                      |     ● |
                       -------
                      """;


        String dice4= """
                       -------
                      | ●   ● |
                      |       |
                      | ●   ● |
                       -------
                      """;

        String dice5= """
                       -------
                      | ●   ● |
                      |   ●   |
                      | ●   ● |
                       -------
                       """;


        String dice6= """
                       -------
                      | ●   ● |
                      | ●   ● |
                      | ●   ● |
                       -------
                       """;

        switch (roll){
            case 1-> System.out.println(dice1);
            case 2-> System.out.println(dice2);
            case 3-> System.out.println(dice3);
            case 4-> System.out.println(dice4);
            case 5-> System.out.println(dice5);
            case 6-> System.out.println(dice6);

        }
    }
}

