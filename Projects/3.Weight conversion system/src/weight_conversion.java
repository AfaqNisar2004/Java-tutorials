import java.util.Scanner;

public class weight_conversion {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        // Weight conversion System

        double option;
        double weight;
        double new_weight;

        System.out.print("Welcome to Weight convertor: ");

        System.out.println("\nChoose your option!");
        System.out.println("1:Covert lbs to kg!");
        System.out.println("2:Convert kg to lbs!");
        option=scanner.nextDouble();


        if ( option==1) {
            System.out.print("Enter the weight in kg: ");
            weight=scanner.nextDouble();
            new_weight=weight*0.45359237;
            System.out.println("The new weight is: "+new_weight+" lbs");


        } else if (option==2) {
            System.out.print("Enter the weight in lbs: ");
            weight=scanner.nextDouble();
            new_weight=weight*2.22;
            System.out.println("The new weight is: "+new_weight+" kg");
        } else
            System.out.println("Invalid choice!");

        scanner.close();
    }
}

