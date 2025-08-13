import java.util.Scanner;

public class square_of_num {
    public static void main(String[]args){

        Scanner scanner=new Scanner(System.in);
        double num;
        System.out.println("Enter number");
        num=scanner.nextDouble();

        for(int i=0;i<=num;i++){

            System.out.println(Math.pow(i,2));
            scanner.close();
        }
        scanner.close();
    }
}
