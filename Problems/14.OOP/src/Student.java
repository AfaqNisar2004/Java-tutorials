class Student1{

    String name="John";
    int age = 14;
    char grade =  'A';

    void introduce(){
        System.out.print("My name is "+name+" my age is "+age+" and my grade is "+grade+".");

    }

}

public class Student {

    public static void main(String[] args){

        Student1 student = new Student1();

        student.introduce();

    }

}
