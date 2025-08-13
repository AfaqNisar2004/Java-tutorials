/*Object = An entity that holds data (attributes)
           and perform some actions (methods)*/

class Car{
int model=2020;
String name = "Ferrari";
String color = "Matte Red";


void brake(){
    System.out.print("The brake is damaged");
}
void start(){
    System.out.print(" dont start the car!");
}
}

public class tut14 {
    public static void main(String []args){

        Car car = new Car();  //car is an object and new Car() is a constructor

        System.out.println("Model:" +car.model);
        System.out.println("Name:" +car.name);
        System.out.println("Color:" +car.color);

        car.brake();
        car.start();

    }
}
