import java.util.Scanner;
public class Hours_to_minutes {
    public static void main(String []args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the hours");
        double hours=scanner.nextDouble();
        Double minutes=hours*60;
        System.out.print("Minutes: " +minutes);
        scanner.close();
    }

}
