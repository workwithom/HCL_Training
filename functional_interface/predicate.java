package functional_interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class predicate {
    static void main() {
        Predicate<Integer> isEven = n -> n % 2 == 0 ;
        Predicate<Integer> eligible = percentage -> percentage >= 60;

        System.out.println(isEven.test(2));
        System.out.println(eligible.test(75));

        Predicate<Integer> result = isEven.and(eligible);
        System.out.println(result.test(15));
        System.out.println(result.test(76));

        List<Integer> list = Arrays.asList(2,3,4,5,6,7,8,9);
        list.stream()
            .filter(isEven)
            .forEach(System.out :: println);
     }
}
