import java.util.Random;

public class Colour_picker {
    public static void main(String args[]){
        Random random =new Random();

        String color[]={"Red","Blue","Green","Yellow","Purple"};
        String selected=color[random.nextInt(color.length)];
        System.out.println("Your color of the day is "+selected);

    }
}
