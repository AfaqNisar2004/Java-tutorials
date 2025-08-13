public class tut7 {

    public static void main(String[]args) {

        //Logical operators
        //  && AND
        //    ||  OR
        //    !   NOT

        int weather = -10;
        boolean issunny = true;
        if (weather <= 30 && weather >= 0 && issunny) {
            System.out.println("The weather is good");

        } else if (weather <= 30 && weather >= 0 && !issunny) {
            System.out.println("The weather is cloudy");
        } else if (weather <= 30 || weather < 0 ||issunny) {
            System.out.println("It is too cold");
        }
    }
}
