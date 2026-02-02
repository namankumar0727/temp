package L1Java8.Function;

import java.util.function.Function;
import java.util.*;

public class FunctionCollection {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("a", "b", "c", "d", "e");
        Function<String, String> toUpper = s -> {
            return s.toUpperCase();
        };
        names.forEach(n -> System.out.print(toUpper.apply(n) + " "));
    }
}
