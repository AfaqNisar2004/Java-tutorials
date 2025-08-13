import java.util.Scanner;

public class Borrow_system {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int borrowedCount = 0;
        int lentCount = 0;


        String[] borrowedNames = new String[10];
        int[] borrowedAmounts = new int[10];

        String[] lentNames = new String[10];
        int[] lentAmounts = new int[10];

        int choice;

        do {
            System.out.println("\n------ Borrow manager ------");
            System.out.println("1. Add Borrowed Loan");
            System.out.println("2. Add Lent Loan");
            System.out.println("3. View Borrowed Loans");
            System.out.println("4. View Lent Loans");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter name: ");
                borrowedNames[borrowedCount] = scanner.next();
                System.out.print("Enter amount: ");
                borrowedAmounts[borrowedCount] = scanner.nextInt();
                borrowedCount++;
            }

            else if (choice == 2) {
                System.out.print("Enter name: ");
                lentNames[lentCount] = scanner.next();
                System.out.print("Enter amount: ");
                lentAmounts[lentCount] = scanner.nextInt();
                lentCount++;
            }

            else if (choice == 3) {
                System.out.println("\n--- Borrowed Loans ---");
                for (int i = 0; i < borrowedCount; i++) {
                    System.out.println(borrowedNames[i] + " - Rs " + borrowedAmounts[i]);
                }
            }

            else if (choice == 4) {
                System.out.println("\n--- Lent Loans ---");
                for (int i = 0; i < lentCount; i++) {
                    System.out.println(lentNames[i] + " - Rs " + lentAmounts[i]);
                }
            }

        } while (choice != 5);

        System.out.println("Goodbye!");
        scanner.close();
    }
}
