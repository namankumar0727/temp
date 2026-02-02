package L1Java8.Consumer;

import java.util.function.Consumer;

public class ConsumerChaining {
    public static void main(String[] args) {
        Consumer<String> Upper = s -> {
            System.out.println(s.toUpperCase());
        };
        Consumer<String> Length = s -> {
            System.out.println(s.length());
        };

        Upper.andThen(Length).accept("Hey! I am studying Consumer");

    }
}
