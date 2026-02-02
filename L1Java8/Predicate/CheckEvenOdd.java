package L1Java8.Predicate;

import java.util.*;
import java.util.function.Predicate;

public class CheckEvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Predicate<Integer> check = n -> n % 2 == 0;
        int n = sc.nextInt();

        System.out.println(check.test(n));

        sc.close();
    }
}
