import java.util.Scanner;
public class Interest_calculator {
    public static void main (String[]args){
        double principal=0;
        double rate=0;
        double time=0;
        Scanner scanner=new Scanner(System.in);
        System.out.print("Principal:");
        principal=scanner.nextDouble();
        System.out.print("Rate:");
        rate=scanner.nextDouble();
        System.out.print("Time:");
        time=scanner.nextDouble();
        double interest =principal*rate*time/100;
        System.out.print("Interest: "+interest);
        scanner.close();

    }

}
