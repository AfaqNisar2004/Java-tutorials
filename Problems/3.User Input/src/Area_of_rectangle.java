import java.util.Scanner;

public class Area_of_rectangle{
    public static void main(String[] args) {
        double width=0;
        double height=0;
        double area=0;
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the width:");
        width= scanner.nextDouble();
        System.out.print("Enter the value of height:");
        height = scanner.nextDouble();

        area=width*height;
        System.out.print("The area of rectangle: " +area +" cm*cm" );
        scanner.close();

    }

}

