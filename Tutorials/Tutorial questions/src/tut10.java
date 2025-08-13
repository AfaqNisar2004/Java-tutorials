public class tut10 {
    public static void main(String []args){

        // Method overloading= creating multiple methods having same name  but with different lsit of parameters


        String pizza=bakepizza("Thick","Mozzarella");

        System.out.println(pizza);


    }
    static String bakepizza(String bread){
        return bread+" pizza";
    }
    static String bakepizza(String bread,String cheeze) {
    return "Thick" +" "+cheeze+" pizza";

    }
}
