package mini_hackathon_1_dec;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


/* question:
Employee Management System
Use Lambda Expressions, Predicate, Function, Consumer, Supplier and Method References.

Problem statement: Create an Employee Management System that performs the following operations:
1. Store employee records.
2. Filter employees whose salary is greater than ₹40,000.
3. Convert employee names into uppercase.
4. Display employee details.
5. Supply a default employee name.
6. Display all employee names using Method Reference.
*/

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
        System.out.println("Employee name: " + this.name + " , Employee age: " + this.age +" , Employee salary: " + this.salary);
    }

}
public class Employee_Management_System {
     static void main() {

        Employee e1 = new Employee("Rahul" , 34 , 50000);
        Employee e2 = new Employee("Rohan" , 37 , 45000);
        Employee e3 = new Employee("Om" , 26 , 30000);

        List<Employee> employees = new ArrayList<>(Arrays.asList(e1, e2, e3));


        Predicate<Employee> highSalary = e -> e.salary > 40000;
        System.out.println("high salary employees:");
        employees.stream()
                .filter(highSalary)
                .forEach(Employee::Display);


        Function<Employee,String> uppercase = e -> e.name.toUpperCase();
        System.out.println(" employees name in uppercase:");
        employees.stream()
                 .map(uppercase)
                 .forEach(System.out::println);


        Supplier<Employee> defaultEmployee = Employee::new;
        employees.add(defaultEmployee.get());


        Consumer<Employee> displayDetails = Employee::Display;
        System.out.println("all employee details: ");
        employees.forEach(displayDetails);





    }
}



