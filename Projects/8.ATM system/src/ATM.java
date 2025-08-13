import java.util.Scanner;

public class ATM {

    static int Exit;
    static int choice = 0;
    static double currentbalance = 100000;
    static double remaining_balance = 0;
    static int subchoice;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (choice != 4) {

            System.out.println("*************************");
            System.out.println("Banking ATM System");
            System.out.println("*************************");
            System.out.println("1.Select Account");
            System.out.println("2 Account balance");
            System.out.println("3.Widraw cash");
            System.out.println("4.Exit");
            System.out.print("Enter the choice (1-4): ");
            choice = scanner.nextInt();

            System.out.println("*************************");

            switch (choice) {
                case 1 -> SelectAccount();
                case 2 -> Accountbalance(currentbalance);
                case 3 -> Widraw();
                case 4 -> Exit();
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void SelectAccount() {
        System.out.println("1.Current account");
        System.out.println("2.Savings account");
        subchoice = scanner.nextInt();

        if (subchoice == 1) {
            System.out.println("Current Account is selected");
        } else if (subchoice == 2)
            System.out.println("Savings Account is selected/You dont have savings account");
        else
            System.out.println("Invalid choice");
    }

    static void Accountbalance(double currentbalance) {
        System.out.println("Account balance");
        System.out.println("1. Current Account");
        System.out.println("2. Savings Account");
        subchoice = scanner.nextInt();

        if (subchoice == 1)
            System.out.println("The balance of Current Account is " + currentbalance + " Rs.");
        else if (subchoice == 2)
            System.out.println("You dont have savings account");

    }

    static void Widraw() {
        System.out.println("1.Current account");
        System.out.println("2.Savings account");
        subchoice = scanner.nextInt();

        if (subchoice == 1) {
            System.out.print("Enter the widrawl amount: ");
            remaining_balance = scanner.nextDouble();
            double balance = currentbalance;
            currentbalance -= remaining_balance;
            System.out.printf("Transaction Successful: %.1f Rs\n", balance);

        } else if (subchoice == 2)
            System.out.println("You dont have savings account");
    }

    static void Exit() {
        System.out.println("1.Exiting");
        System.out.println("Thank you for using this ATM!");
        scanner.close();
    }
}