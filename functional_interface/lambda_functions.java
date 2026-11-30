package functional_interface;


@FunctionalInterface
interface Display {
    void display();
}

@FunctionalInterface
interface ShowName {
    void showName(String name);
}

@FunctionalInterface
interface calculate {
    int Calculate(int a, int b);
}

@FunctionalInterface
interface result {
    int marks(int a, int b, int c);
}

public class lambda_functions {
    public static void main() {
        Display d = () -> System.out.println("displaying");
        ShowName str = name -> System.out.println("Name: " + name);
        calculate cal = (a, b) -> a * b;
        result r = (a, b, c) -> (a + b + c) / 3;


        d.display();
        str.showName("Alex");
        System.out.println("Product: " + cal.Calculate(5, 4));
        System.out.println("Average: " + r.marks(80, 90, 85));
    }
}
