
class Mobile{
    String Brand = "Apple Iphone 12 pro max";
    int price = 150000;

     String call(String callus){
        return callus;
    }
     String sendmessage(String messageus){
        return messageus;
    }
 }
public class phone {
    public static void main(String args []){

        Mobile mobile = new Mobile();

        String callus = mobile.call("The mobile phone brand is "+mobile.Brand+ " and the price is "+ mobile.price+
                        " for furthur information call from Whatsapp");


        String messageus = mobile.sendmessage(" or message us on whatsapp");

        System.out.print(callus);
        System.out.print(messageus);


    }
}
