package functional_interface;


import java.util.function.Consumer;

class Student{
    String name ;
    int age ;
    Student(String name , int age){
        this.name = name ;
        this.age = age;
    }
}
public class consumer {
    static void main() {
        Consumer<Student> display = s -> {
            System.out.println("Name : " + s.name);
            System.out.println("Age : " + s.age);
        };

        Student s1 = new Student("rahul" , 22);

        display.accept(s1);
    }
}
