import java.util.Random;
public class Dice_roller {
    public static void main(String[]args){
        Random random=new Random();

        int num;
        num=random.nextInt(1,7);
        System.out.println("The Dice roll has number: "+num);
    }
}
