import java.util.Scanner;

public class Circumference {
    public static void main(String []args){
        //circumference of circle
        Scanner scanner = new Scanner(System.in);

        double radius;
        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();

        double circumference = 2*Math.PI*radius;

        System.out.println("The circumderence is: "+circumference+"cm");
        scanner.close();

    }
}
