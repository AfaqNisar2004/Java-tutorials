import java.util.Scanner;

public class Shopping_cart {
    public static void main(String []args){

        Scanner scanner=new Scanner(System.in);

        String item;
        double price;
        int quantity=0;
        String currency ="Pkr";
        double total;

        System.out.print("What item would you like to buy:? ");
        item = scanner.nextLine();

        System.out.print("How much quantity do you want: ");
        quantity=scanner.nextInt();

        System.out.print("What is the price : ");
        price =scanner.nextDouble();
        total= price * quantity;

        System.out.print("You bought " + quantity +" " + item +"s");
        System.out.print("\nYour total is  bill " + currency + total);

        scanner.close();


    }
}
