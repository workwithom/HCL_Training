package mini_hackathon_1_dec;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee{
    String name;
    int age;
    int salary;

    Employee(String name , int age , int salary){
        this.name = name;
        this.age = age;
        this.salary = salary ;
    }
    Employee(){
    this ("Unknown" ,-1 ,-1);
}
    void Display(){
        System.out.println("Employee name: " + this.name + "  Employee age: " + this.age +"  Employee salary: " + this.salary);
    }

}
public class Employee_Management_System {
     static void main() {

        Employee e1 = new Employee("Rahul" , 34 , 50000);
        Employee e2 = new Employee("Rohan" , 37 , 45000);
        Employee e3 = new Employee("Om" , 26 , 30000);

        List<Employee> employees = new ArrayList<>(Arrays.asList(e1, e2, e3));

        Predicate<Employee> highSalary = e -> e.salary > 40000;

        Function<Employee,Employee> uppercase = e -> {
            e.name = e.name.toUpperCase();
            return e;
        };

        Consumer<Employee> displayDetails = Employee::Display;

        employees.stream()
                .filter(highSalary)
                .map(uppercase)
                .forEach(displayDetails);


        Supplier<Employee> defaultEmployee = Employee::new;
        employees.add(defaultEmployee.get());

        employees.stream()
                .map(uppercase)
                .forEach(displayDetails);
    }
}
