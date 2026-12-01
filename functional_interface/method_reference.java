package functional_interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


public class method_reference {
    static void main() {
        Function<String,Integer> convert = Integer::parseInt;
        System.out.println(convert.apply("123"));

        List<String> names = Arrays.asList("rahul" , "ritik" , "abhi" , "mohit");

        System.out.println(names);
        names.sort(String::compareToIgnoreCase);
        System.out.println(names);
    }
}
