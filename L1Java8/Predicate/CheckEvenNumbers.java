package L1Java8.Predicate;

import java.util.*;
import java.util.function.Predicate;

public class CheckEvenNumbers {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5);

        Predicate<Integer> check = n -> n % 2 == 0;

        for (Integer i : list) {
            System.out.println(check.test(i));
        }

    }
}
