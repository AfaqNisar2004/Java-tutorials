import java.util.Scanner;
public class eligibility_of_voting {
    public static void main(String []args) {
        Scanner scanner= new Scanner(System.in);

        int age;
        System.out.print("Enter the age: ");
        age=scanner.nextInt();
        if (age>=18){
            System.out.println("Eligible to vote!");
        }
        else{
            System.out.println("Not eligible to vote!");
        }
        scanner.close();

    }
}
