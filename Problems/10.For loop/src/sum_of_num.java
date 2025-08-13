import java.util.Scanner;

public class sum_of_num {
    public static void main(String[]args){

        Scanner scanner=new Scanner(System.in);
        int num;
        System.out.print("Enter a number: ");
        num=scanner.nextInt();
        int sum=0;

        for (int i=1;i<=num;){
            sum+=i;
            i++;
        }
        System.out.println(sum);
        scanner.close();
    }
}
