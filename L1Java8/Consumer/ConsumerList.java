package L1Java8.Consumer;

import java.util.*;
import java.util.function.*;

public class ConsumerList {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        Consumer<Integer> consumer = c -> {
            System.out.print(c);
        };

        list.forEach(consumer);

    }
}
