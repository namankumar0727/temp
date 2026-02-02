package L1Java8.Function;

import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {

        Function<Integer, Integer> intoTwo = n -> n * 2;
        Function<Integer, Integer> square = n -> n * n;

        System.out.println(intoTwo.andThen(square).apply(5));

        System.out.println(intoTwo.compose(square).apply(5));

    }
}
