package functional_interface;
import java.util.function.Function;
public class function {
    static void main() {
        Function<Integer,Integer>  square = n -> n*n;
        Function<String,String>  uppercase = String::toUpperCase;  // str ->str.toUpperCase();
        System.out.println(square.apply(5));
        System.out.println(uppercase.apply("java Programming"));

        Function<Integer,Integer>  multiply = n -> n*2;
        Function<Integer,Integer>  add = n -> n+10;

        Function<Integer,Integer>  result = multiply.andThen(add);
        System.out.println(result.apply(5));

        Function<Integer,Integer>  result2 = multiply.compose(add);
        System.out.println(result2.apply(5));
    }
}
