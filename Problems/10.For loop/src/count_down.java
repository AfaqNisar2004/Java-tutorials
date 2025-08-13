import java.util.Scanner;

public class count_down {
    public static void main(String []args){

        Scanner scanner=new Scanner(System.in);

        int start;
        System.out.println("Enter the number from where countdown starts: ");
        start=scanner.nextInt();

        for(int i=start;i>=0;i--){
            System.out.println(i+" ");

            scanner.close();
        }
    }
}
