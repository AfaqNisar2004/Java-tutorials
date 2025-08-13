import java.util.Scanner;

public class Temperature_conversion {
    public static void main(String[]args){

        Scanner scanner= new Scanner(System.in);
        double temp1;
        double temp2;
        String unit;

        System.out.print("Enter the temperature: ");
        temp1=scanner.nextDouble();

        System.out.println("Conversion of Celcius to Fahrenheit(C or F)");
        unit=scanner.nextLine();

        temp2=(unit.equals("C"))? (temp1-32)*5/9:(temp1*5/9)+32;
        scanner.close();
    }
}
