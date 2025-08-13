public class tut13 {
    public static void main(String[] args) {

        //2d arrays= is an array where each element is an array used for
        //           storing data in the form of matrices.



        String[][] stocks = {{"Mango", "Orange", "Apple"},
                            {"potato", "Onion", "Tomato"},
                            {"Wheat", "corn", "Oats"}};

        for (String[] stock : stocks) {
            for (String item : stock) {

                System.out.print( item+" ");
            }
            System.out.println(" ");
        }
    }
}