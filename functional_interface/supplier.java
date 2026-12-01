package functional_interface;

import java.time.LocalDateTime;
import java.util.function.Supplier;

public class supplier {
    static void main() {
        Supplier<LocalDateTime> dateTime = () -> LocalDateTime.now();
        System.out.println(dateTime.get());
    }
}
