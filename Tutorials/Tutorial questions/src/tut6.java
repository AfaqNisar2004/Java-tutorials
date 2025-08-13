public class tut6 {
    public static void main(String[] args) {

        // Enhanced switch are updated form of switches
       /* String day = "Friday";
        switch (day) {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("It  is a working day");
            case "Saturday", "Sunday" -> System.out.println("It is a week end");
            default -> System.out.println("No day ");*/


            String weather="Cloudy";

            switch (weather){
                case "Cloudy"-> System.out.println("The weather is not good!");
                case "Sunny"-> System.out.println("The weather is very good");

                default -> System.out.println("Weather is rainy");
        }
    }
}
