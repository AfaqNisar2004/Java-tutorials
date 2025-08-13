import java.util.Scanner;

public class Circumference {
    public static void main(String[] args) {
        double radius=0;
        double pi=0;
        double circumference=0;
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the radius:");
        radius= scanner.nextDouble();
        System.out.print("Enter the value of pi:");
        pi = scanner.nextDouble();

        circumference=2*pi*radius;
        System.out.print("The circumference of circle: " +circumference  );
        scanner.close();

    }

}
