package functional_interface;


interface Greeting {
    void sayHello();
}
public class before_java8 {
     static void main() {

        Greeting greeting = new Greeting() {   //// anonymous inner class

            @Override
            public void sayHello() {
                System.out.println("Java");
            }
        };

        greeting.sayHello();
    }
}
