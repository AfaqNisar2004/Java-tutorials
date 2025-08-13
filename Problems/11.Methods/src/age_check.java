import java.util.Scanner;

public class age_check {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        boolean is18=false;

        agecheck(is18);

        if(is18){
            System.out.println("you are eligbible");
        }
        else
            System.out.println("not eligible");
    }
        static boolean agecheck (boolean is18){
        return is18;
    }
}

