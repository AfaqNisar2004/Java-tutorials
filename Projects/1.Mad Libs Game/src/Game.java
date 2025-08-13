import java.util.Scanner;
public class Game {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        String Adjective1;
        String Noun1;
        String Noun2;
        String Adjective2;
        String Adjective3;
        String verb1;
        String verb2;

        System.out.print("Enter the Noun:");
        Noun1=scanner.nextLine();

        System.out.print("Enter the Adjective1:");
        Adjective1=scanner.nextLine();

        System.out.print("Enter the Adjective2:");
        Adjective2=scanner.nextLine();

        System.out.print("Enter the Noun:");
        Noun2=scanner.nextLine();

        System.out.print("Enter the verb1:");
        verb1=scanner.nextLine();

        System.out.print("Enter the verb2:");
        verb2=scanner.nextLine();

        System.out.print("Enter the Adjective3:");
        Adjective3=scanner.nextLine();

        System.out.print("A quick brown " + Noun1 + " jumps " + Adjective1 + " the " + Adjective2);
        System.out.print(" " + Noun2);
        System.out.println(" and starts to " + verb1 + " in the most " + Adjective3 + " way.");
        System.out.println("Everyone around begins to " + verb2 + " with joy.");
        scanner.close();

    }
}
