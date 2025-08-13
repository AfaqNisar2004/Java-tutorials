import java.util.Scanner;

public class contact_book {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = new String[10];
        String[] numbers = new String[10];
        int contactCount = 0;
        int choice = 0;

        do {
            System.out.println("\n------ Welcome to Afaq Contact Book -------");
            System.out.println("1. Add contact");
            System.out.println("2. View all contacts");
            System.out.println("3. Search contact");
            System.out.println("4. Delete contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                names[contactCount] = scanner.nextLine();
                System.out.print("Enter phone number: ");
                numbers[contactCount] = scanner.nextLine();
                contactCount++;

            } else if (choice == 2) {
                for (int i = 0; i < contactCount; i++) {
                    System.out.println((i + 1) + ". Name: " + names[i] + ", Phone: " + numbers[i]);
                }

            } else if (choice == 3) {
                System.out.print("Enter name to search: ");
                String searchName = scanner.nextLine();
                boolean found = false;

                for (int i = 0; i < contactCount; i++) {
                    if (names[i].equalsIgnoreCase(searchName)) {
                        System.out.println("Found: " + names[i] + " - " + numbers[i]);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Contact not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter name to delete: ");
                String deleteName = scanner.nextLine();
                boolean deleted = false;

                for (int i = 0; i < contactCount; i++) {
                    if (names[i].equalsIgnoreCase(deleteName)) {
                        for (int j = i; j < contactCount - 1; j++) {
                            names[j] = names[j + 1];
                            numbers[j] = numbers[j + 1];
                        }
                        contactCount--;
                        deleted = true;
                        System.out.println("Contact deleted.");
                        break;
                    }
                }

                if (!deleted) {
                    System.out.println("Contact not found.");
                }

            } else if (choice == 5) {
                System.out.println("Exiting Contact Book. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please select from 1 to 5.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
