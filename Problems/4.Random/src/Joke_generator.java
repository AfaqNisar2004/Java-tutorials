import java.util.Random;

public class Joke_generator {
    public static void main(String[] args) {
        Random random = new Random();

        String[] jokes = {
                "Why don't scientists trust atoms? Because they make up everything!.",
                "What do you call a fake noodle? An impasta.",
                "Why did the scarecrow win an award? Because he was outstanding in his field!",
                "I told my wife she was drawing her eyebrows too high. She looked surprised.",
                "What do you call cheese that isn't yours? Nacho cheese!"
        };
        String Jokes = jokes[random.nextInt(jokes.length)];
        System.out.println(Jokes);
    }
}
