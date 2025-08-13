import java.util.Random;

public class coin_toss {
    public static void main(String[] args) {
        Random random = new Random();
        int toss = random.nextInt(2);

        if (toss == 0) {
            System.out.println("Head");
        } else {
            System.out.println("Tail");
        }
    }
}
