import java.util.Scanner;
public class temperature_checker {
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        float temperature;
        System.out.print("Enter the temperature: ");
        temperature=scanner.nextFloat();
        if (temperature>30){
            System.out.println("It's hot");
        }
        else if(temperature<15){
            System.out.println("It's cold    " );
        }
        else
        {
            System.out.println("The weather is pleasant");
        }
        scanner.close();
    }
}
