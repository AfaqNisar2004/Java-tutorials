public class tut11 {
    public static void main(String []args){

        // Arrays= Collection of same datatypes is known as arrays.

        String[] fruits={"Apple","Orange","Pineapple","Banana","Peach"};

        for(String fruit:fruits){//Enhanced for loop
            System.out.println(fruit);
        }
        for(int i =0;i< fruits.length;i++){//.length is an array property

            System.out.println(fruits[i]);

            String [] foods=new String[3];//Empty String of size 3

            foods[0]="Pizza";
            foods[1]="Burger";
            foods[2]="Fries";

            System.out.println(foods[2]);
        }
    }
}
