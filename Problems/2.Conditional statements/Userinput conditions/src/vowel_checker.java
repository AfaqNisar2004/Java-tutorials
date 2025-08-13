import java.util.Scanner;

public class vowel_checker {
    public static void main(String []args){
        Scanner scanner=new Scanner(System.in);
        char alphabet;
        System.out.print("Enter the Alphabet: ");
        alphabet= scanner.next().toUpperCase().charAt(0);
        if (alphabet =='A'||alphabet =='E'||alphabet =='I'||alphabet =='O'||alphabet =='U'){
            System.out.println("It is a vowel!");

        }
        else{
            System.out.println("It is consonant");
        }
         scanner.close();

    }

}
