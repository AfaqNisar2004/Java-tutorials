import java.util.Scanner;

public class even_numbers {
    public static void main(String []args){

        Scanner scanner=new Scanner(System.in);

        int num;
        int i=1;
        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        while (i<=num){
            if(i%2==0){
                System.out.println(i);
            }
            i++;
        }
    }
}
