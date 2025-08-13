public class tut9 {
    public static void main(String[] args) {

        String name = "Afaq";
        int age = 20;
        //  Methods=reusable block of code that is executed when called.

        Hello(name,age); // value or arguements passed
        Hello(name,age); // arguements= real values passed in a method
    }
// method is called using static
    static void Hello(String personname,int age) {// parameters passed within the  method for printing the variable
        System.out.println("Hello my friend " + personname+" you are "+age+" years old!");
    }
}
