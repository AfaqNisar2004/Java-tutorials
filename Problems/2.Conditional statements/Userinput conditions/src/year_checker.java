import java.util.Scanner;
public class year_checker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year;
        System.out.print("Enter the year: ");
        year = scanner.nextInt();

        if ((year% 4==0)  &&  (year%100!=0) || ( year % 400 == 0)) {
            System.out.println("It is leap year!");
        } else {
            System.out.println("It is not leap year!");

        }
        scanner.close();
    }
}
