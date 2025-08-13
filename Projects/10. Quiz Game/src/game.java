import java.util.Scanner;

public class game {
    public static void main(String[] args) {

        String[] questions = {"1.Who is the current prime minister of Pakistan?", "2.Who is the Ceo if Tesla and SpaceX?",
                "3.Python was made by?", "4.Which part of computer is considered brain",
                "5.Round robin algo consists of?", "6.What is the full form of FAANG program?"};

        String[][] options = {{"1.Imran Khan", "2.Nawaz Sharif", "3.Asif Ali Zardari", "4.Shahbaz Sharif"},
                {"1.Jeff Bezoz", "2.Mark Zukerberg", "3.Elon Musk", "4.Steve Jobs"},
                {"1.Guido van Rossum", "2.Bjarne Stroustrup", "3. Rasmus Lerdorf", "4.James Gosling"},
                {"1.Gpu", "2.Ram", "3.Cpu", "4.Registers"},
                {"1.The process with the shortest execution", "2.Time quantum",
                        "3.Divides processes into different queues", "4.assigned priorities"},
                {"1.Facebook, Apple, Amazon, Netflix,Google,","2.Firefox, Android, Acer, Nvidia, GitHub",
                        "3.Facebook, Adobe, Alibaba, Netflix, GitLab", "4.Fedora, Apple, Asus, Nokia, Google"}};

        int[] answers = {4, 3, 1, 3, 2, 1};
        int score=0;
        int guess;

        Scanner scanner = new Scanner(System.in);
        System.out.println("**************************");
        System.out.println("Welcome to  Java Quiz");
        System.out.println("**************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("***************");
                System.out.println("Correct answer!");
                System.out.println("***************");
                score++;

            } else {
                System.out.println("***************");
                System.out.println("Wrong answer!");
                System.out.println("***************");
            }
        }

        System.out.print("Your score is: "+ score +" out of "+questions.length);
        scanner.close();

    }
}

