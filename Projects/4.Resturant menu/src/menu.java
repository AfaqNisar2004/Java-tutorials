import java.util.Scanner;

public class menu {
    public static void main(String[] args) {

        int category;
        String item_no;
        int quantity;
        double multiplier;
        int price;

        Scanner scanner = new Scanner(System.in);
        System.out.println("********************************");
        System.out.print("Welcome to JAVA FOOD service!");
        System.out.println("\n********************************");
        System.out.println("1:Burgers");
        System.out.println("2:Pizza");
        System.out.println("3:Rice");
        System.out.println("4:Drinks");
        System.out.println("5:Deserts");
        System.out.println("6:Exit");
        System.out.println("********************************");

        System.out.println("\nSelect the category from (1-6)");
        category = scanner.nextInt();
        scanner.nextLine();

        if (category == 1) {
            System.out.println("select the item:");
            System.out.println("1a. Zinger Burger ₨500");
            System.out.println("1b. Chicken Burger ₨300");
            System.out.println("1c. Beef Burger ₨350");
            System.out.println("1d. Egg Cheese Burger ₨700");
            System.out.println("1e. Grill Beef Cheese Burger ₨800");
            item_no = scanner.nextLine();

            if (item_no.equalsIgnoreCase("1a")) {
                price = 500;
            } else if (item_no.equalsIgnoreCase("1b")) {
                price = 300;
            } else if (item_no.equalsIgnoreCase("1c")) {
                price = 350;
            } else if (item_no.equalsIgnoreCase("1d")) {
                price = 700;
            } else if (item_no.equalsIgnoreCase("1e")) {
                price = 800;
            } else {
                System.out.println("Invalid item code!");
                return;
            }

        } else if (category == 2) {
            System.out.println("select the item:");
            System.out.println("2a. Chicken Fajita ₨700");
            System.out.println("2b. Tikka Pizza ₨750");
            System.out.println("2c. Pepperoni ₨800");
            System.out.println("2d. Veggie Supreme ₨650");
            System.out.println("2e. Malai Boti Pizza ₨850");
            item_no = scanner.nextLine();

            if (item_no.equalsIgnoreCase("2a")) {
                price = 700;
            } else if (item_no.equalsIgnoreCase("2b")) {
                price = 750;
            } else if (item_no.equalsIgnoreCase("2c")) {
                price = 800;
            } else if (item_no.equalsIgnoreCase("2d")) {
                price = 650;
            } else if (item_no.equalsIgnoreCase("2e")) {
                price = 850;
            } else {
                System.out.println("Invalid item code!");
                return;
            }

        } else if (category == 3) {
            System.out.println("select the item:");
            System.out.println("3a. Chicken Biryani ₨220");
            System.out.println("3b. Beef Pulao ₨250");
            System.out.println("3c. Veg Fried Rice ₨180");
            System.out.println("3d. Chicken Chinese Rice ₨300");
            System.out.println("3e. White Rice with Curry ₨200");
            item_no = scanner.nextLine();

            if (item_no.equalsIgnoreCase("3a")) {
                price = 220;
            } else if (item_no.equalsIgnoreCase("3b")) {
                price = 250;
            } else if (item_no.equalsIgnoreCase("3c")) {
                price = 180;
            } else if (item_no.equalsIgnoreCase("3d")) {
                price = 300;
            } else if (item_no.equalsIgnoreCase("3e")) {
                price = 200;
            } else {
                System.out.println("Invalid item code!");
                return;
            }

        } else if (category == 4) {
            System.out.println("select the item:");
            System.out.println("4a. Pepsi 500ml ₨70");
            System.out.println("4b. 7up 500ml ₨70");
            System.out.println("4c. Pakola Ice Cream Soda ₨60");
            System.out.println("4d. Fresh Lemon Soda ₨90");
            System.out.println("4e. Rooh Afza ₨50");
            item_no = scanner.nextLine();

            if (item_no.equalsIgnoreCase("4a")) {
                price = 70;
            } else if (item_no.equalsIgnoreCase("4b")) {
                price = 70;
            } else if (item_no.equalsIgnoreCase("4c")) {
                price = 60;
            } else if (item_no.equalsIgnoreCase("4d")) {
                price = 90;
            } else if (item_no.equalsIgnoreCase("4e")) {
                price = 50;
            } else {
                System.out.println("Invalid item code!");
                return;
            }

        } else if (category == 5) {
            System.out.println("select the item:");
            System.out.println("5a. Gulab Jamun (2 pcs) ₨80");
            System.out.println("5b. Russian Salad ₨270");
            System.out.println("5c. Choco Ice Cream ₨250");
            System.out.println("5d. Shahi Kheer ₨150");
            System.out.println("5e. Rabri Falooda ₨200");
            item_no = scanner.nextLine();

            if (item_no.equalsIgnoreCase("5a")) {
                price = 80;
            } else if (item_no.equalsIgnoreCase("5b")) {
                price = 270;
            } else if (item_no.equalsIgnoreCase("5c")) {
                price = 250;
            } else if (item_no.equalsIgnoreCase("5d")) {
                price = 150;
            } else if (item_no.equalsIgnoreCase("5e")) {
                price = 200;
            } else {
                System.out.println("Invalid item code!");
                return;
            }

        } else {
            System.out.println("Invalid category selected!");
            return;
        }

        System.out.println("Choose size (X / XL / XXL):");
        String size = scanner.nextLine();

        if (size.equalsIgnoreCase("X")) {
            multiplier = 1.0;
        } else if (size.equalsIgnoreCase("XL")) {
            multiplier = 1.3;
        } else if (size.equalsIgnoreCase("XXL")) {
            multiplier = 1.6;
        } else {
            System.out.println("Invalid size! Defaulting to Small (X).");
            multiplier = 1.0;
        }

        System.out.println("Enter quantity:");
        quantity = scanner.nextInt();

        double totalBill = price * multiplier * quantity;


        System.out.println("\n---------------------------------");
        System.out.println("\t JAVA FOOD SERVICE ");
        System.out.println("\n----------------------------------");
        System.out.println("Item Code: " + item_no.toUpperCase());
        System.out.println("Size: " + size.toUpperCase());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: ₨" + totalBill);
        System.out.println("Thank you for ordering from Java Food Service!");
        System.out.println("----------------------------------");
        System.out.println("              made by Afaq");
    }
}
