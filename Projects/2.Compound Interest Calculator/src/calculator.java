import java.util.Scanner;

public class calculator {
    public static void main(String []args){
        Scanner  scanner = new Scanner(System.in);

        double principle_amount;
        double rate;
        int compound_peryear;
        int number_of_years;
        double amount;

        System.out.print("Enter the principle_amount: ");
        principle_amount= scanner.nextDouble();

        System.out.print("Enter the rate in %: ");
        rate= scanner.nextDouble()/100;

        System.out.print("Enter the compound per year: ");
        compound_peryear= scanner.nextInt();

        System.out.print("Enter the number of years: ");
        number_of_years= scanner.nextInt();

        amount= principle_amount*Math.pow(1+rate/compound_peryear,compound_peryear*number_of_years);

        System.out.println("The amount after interest "+number_of_years+" year is "+amount+" Rs");

      scanner.close();

    }
}
