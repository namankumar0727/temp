package L1Java8.Function;

import java.util.function.Function;

public class FunctionBasic {
    public static void main(String[] args) {
        Function<Integer, Integer> func = n -> n * n;

        System.out.println("The square of the number is " + func.apply(5));
    }
}
