public class tut12 {
    public static void main(String []args){

        //var args= variable arguments allow a method to accept many values and makes a method more flexible,
        //           no need for overloading methods java will pack arguments into array...(ellipse).

        System.out.println(sum(1,2,3,4,5));
    }

    static  int  sum(int...numbers){
        int sum=0;

            for(int number : numbers){

                sum+=number;
            }
            return sum;
        }
    }

