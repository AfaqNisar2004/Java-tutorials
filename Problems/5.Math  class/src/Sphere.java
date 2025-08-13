import java.util.Scanner;

public class Sphere {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        double radius;
        System.out.print("Enter the radius: ");
        radius= scanner.nextInt();

        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        System.out.printf("\nThe volume is: %.1fcm",volume);
        scanner.close();
    }
}
