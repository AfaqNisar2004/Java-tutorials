import java.util.Scanner;
public class print_grade {
    public static void main(String []args){
        Scanner scanner=new Scanner(System.in);
        int marks;
        System.out.println("Enter the marks 0 to 100: ");
        marks=scanner.nextInt();

        if(marks>=90) {
            System.out.println("Grade A");
        }
        else if(marks>=80) {
            System.out.println("Grade B");
        }
        else if(marks>=70) {
            System.out.println("Grade C");
        }
        else{
            System.out.println("Fail");
        }
            scanner.close();
    }
}
