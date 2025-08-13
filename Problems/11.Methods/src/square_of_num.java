import java.util.Scanner;

public class square_of_num {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=scanner.nextInt();

        System.out.println(square(num));
    }

    static double square(double num) {
    return num*num;
    }

}
