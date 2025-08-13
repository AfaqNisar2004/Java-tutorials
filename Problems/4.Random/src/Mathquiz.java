import java.util.Scanner;
import java.util.Random;

public class Mathquiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int num1 = random.nextInt(1, 11);
        int num2 = random.nextInt(1, 11);

        int correctAnswer = num1 + num2;

        System.out.print("What is " + num1 + " + " + num2 + "? ");
        int userAnswer = scanner.nextInt();

        if (userAnswer == correctAnswer) {
            System.out.println("Correct!");
        } else {
            System.out.println("Wrong! The answer was " + correctAnswer);
        }

        scanner.close();
    }
}
