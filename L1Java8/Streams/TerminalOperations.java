package L1Java8.Streams;

import java.util.*;
import java.util.stream.*;

public class TerminalOperations {
    public static void main(String[] args) {

        // Collect Terminal Operation

        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(100).collect(Collectors.toList());

        System.out.print(list);

        // Reduce

        Optional<Integer> optional = list.stream().reduce((x, y) -> x + y);
        System.out.print(optional.get());

        // Any Match, All Match and noneMatch

        List<Integer> list7 = Arrays.asList(4, 2, 6);

        boolean b1 = list7.stream().anyMatch(x -> x % 2 != 0);
        System.out.println(b1);

        boolean b2 = list7.stream().allMatch(x -> x % 2 == 0);
        System.out.println(b2);

        boolean b3 = list7.stream().noneMatch(x -> x % 2 == 0);
        System.out.println(b3);

        // Find First
        System.out.println(list7.stream().skip(1).findFirst().get());

        // Find Any
        System.out.println(list7.stream().findAny().get());

        // String

        String str = "I am currently studing Streams";
        System.out.println(str.chars().filter(x -> x == 'l').count());

    }
}
