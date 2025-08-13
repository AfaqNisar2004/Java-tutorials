import java.util.Scanner;
public class Greater_num {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1;
        System.out.println("Enter  number 1: ");
        num1 = scanner.nextInt();

        int num2;
        System.out.println("Enter  number 2: ");
        num2 = scanner.nextInt();

        System.out.println(Maximum_num(num1, num2));
    }

    static String Maximum_num(int num1, int num2) {
        if (num1>num2) {

            return "Num1 is greater";
        } else {
            return "Num2 is greater";
        }
    }
}
